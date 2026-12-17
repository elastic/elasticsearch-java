---
mapped_pages:
  - https://www.elastic.co/guide/en/elasticsearch/client/java-api-client/current/_other_authentication_methods.html
navigation_title: Other authentication methods
---

# Other authentication methods in the {{es}} Java REST client [_other_authentication_methods]

:::{include} /reference/_snippets/legacy-rest-client.md
:::

## Elasticsearch Token Service tokens [_elasticsearch_token_service_tokens]

If you want the client to authenticate with an Elasticsearch access token, set the relevant HTTP request header. If the client makes requests on behalf of a single user only, you can set the necessary `Authorization` header as a default header as shown in the following example:

```java
RestClientBuilder builder = RestClient.builder(
    new HttpHost("localhost", 9200, "http"));
Header[] defaultHeaders =
    new Header[]{new BasicHeader("Authorization",
        "Bearer u6iuAxZ0RG1Kcm5jVFI4eU4tZU9aVFEwT2F3")};
builder.setDefaultHeaders(defaultHeaders);
```


## Elasticsearch API keys [_elasticsearch_api_keys]

If you want the client to authenticate with an Elasticsearch API key, set the relevant HTTP request header. If the client makes requests on behalf of a single user only, you can set the necessary `Authorization` header as a default header as shown in the following example:

```java
String apiKeyId = "uqlEyn8B_gQ_jlvwDIvM";
String apiKeySecret = "HxHWk2m4RN-V_qg9cDpuX";
String apiKeyAuth =
    Base64.getEncoder().encodeToString(
        (apiKeyId + ":" + apiKeySecret)
            .getBytes(StandardCharsets.UTF_8));
RestClientBuilder builder = RestClient.builder(
    new HttpHost("localhost", 9200, "http"));
Header[] defaultHeaders =
    new Header[]{    new BasicHeader("Authorization",
        "ApiKey " + apiKeyAuth)};
builder.setDefaultHeaders(defaultHeaders);
```


## OAuth2 access tokens and other rotating tokens [_oauth2_access_tokens]

:::{note}
Token providers are available starting with version 9.7 of the Java API client.
:::

{{es}} can authenticate requests with JWT access tokens issued by an external identity provider, such as Okta, Microsoft Entra ID, Keycloak, or Auth0, through a [JWT realm](docs-content://deploy-manage/users-roles/cluster-or-deployment-auth/jwt.md) configured with `token_type: access_token`. These tokens expire, typically after a few minutes, so a fixed `Authorization` header stops working.

Instead, configure a token provider: a function that the client calls before every request to get the current token, which it sends in the `Authorization: Bearer` header.

```java
ElasticsearchClient esClient = ElasticsearchClient.of(b -> b
    .host(serverUrl)
    .useLegacyTransport(true)
    .tokenProvider(() -> tokenSource.currentToken()) // <1>
);
```

1. `tokenSource` stands for the OAuth2 client library used by the application. Examples with common libraries follow.

The token provider follows these rules:

* It's called before every request and again before every retry, on the thread that sends the request or, for retries, on the client's retry thread. Many threads can call it at the same time, so it must be thread-safe. The client doesn't store the token, so the provider must be fast: return a cached token, and get a new one from the identity provider only when the cached one is about to expire. Most OAuth2 client libraries provide this caching.
* If the provider throws an exception, the request fails with that exception and isn't sent. If it returns `null` or a blank string, the request fails with an `IllegalStateException`.
* Setting it together with `token`, `apiKey`, `usernameAndPassword`, or an `Authorization` header in the client's transport options fails with an `IllegalArgumentException` when the client is built.
* It must not use the {{es}} client, and must not block for long: it's called while the client sends a request, and all retries share a single thread.
* It applies to requests sent through `ElasticsearchClient`, `ElasticsearchAsyncClient`, and helpers such as `BulkIngester`. Requests sent directly with the low-level `RestClient` don't use it.

### Using Spring Security [_token_provider_spring_security]

Spring Security's OAuth2 client gets access tokens with the client credentials grant, caches them, and gets a new one shortly before the cached one expires. With Spring Boot, register the identity provider in `application.yml`:

```yaml
spring:
  security:
    oauth2:
      client:
        registration:
          elasticsearch:
            client-id: my-client-id
            client-secret: ${OAUTH_CLIENT_SECRET}
            authorization-grant-type: client_credentials
            scope: elasticsearch
        provider:
          elasticsearch:
            token-uri: https://idp.example.com/oauth2/token
```

Then use an `OAuth2AuthorizedClientManager` as the token provider:

```java
@Bean
OAuth2AuthorizedClientManager authorizedClientManager(
    ClientRegistrationRepository clientRegistrations,
    OAuth2AuthorizedClientService authorizedClients
) {
    return new AuthorizedClientServiceOAuth2AuthorizedClientManager( // <1>
        clientRegistrations, authorizedClients);
}

@Bean
ElasticsearchClient elasticsearchClient(OAuth2AuthorizedClientManager authorizedClientManager) {
    OAuth2AuthorizeRequest authorizeRequest = OAuth2AuthorizeRequest
        .withClientRegistrationId("elasticsearch") // <2>
        .principal("elasticsearch-client") // <3>
        .build();

    return ElasticsearchClient.of(b -> b
        .host(serverUrl)
        .useLegacyTransport(true)
        .tokenProvider(() -> authorizedClientManager.authorize(authorizeRequest)
            .getAccessToken().getTokenValue())
    );
}
```

1. This manager works outside of HTTP requests, for example when a service calls {{es}} on its own behalf.
2. The registration name used in `application.yml`.
3. Any fixed name: Spring Security caches one token per registration and principal.

### Using a library that doesn't cache tokens [_token_provider_without_cache]

Some libraries, such as the [Nimbus OAuth 2.0 SDK](https://connect2id.com/products/nimbus-oauth-openid-connect-sdk), only perform the token request. In that case, the token provider has to cache the token and request a new one before it expires:

```java
public class OAuth2TokenProvider implements Supplier<String> {

    private static final Duration REFRESH_MARGIN = Duration.ofSeconds(60);

    private final TokenRequest tokenRequest; // <1>
    private String token;
    private Instant refreshAt = Instant.MIN;

    // ...

    @Override
    public synchronized String get() { // <2>
        if (Instant.now().isAfter(refreshAt)) {
            AccessToken accessToken = requestToken(); // <3>
            token = accessToken.getValue();
            refreshAt = Instant.now()
                .plusSeconds(accessToken.getLifetime())
                .minus(REFRESH_MARGIN); // <4>
        }
        return token;
    }
}
```

1. A Nimbus client credentials token request, built once with the token endpoint, client ID, and secret.
2. `synchronized` ensures that only one thread requests a new token when the cached one expires.
3. Sends the token request and returns the access token from the response.
4. Request a new token a little before the current one expires, so that requests don't leave with a token that expires on the way. If the identity provider doesn't return an expiration time, `getLifetime()` returns `0`: use a default lifetime instead.

```java
ElasticsearchClient esClient = ElasticsearchClient.of(b -> b
    .host(serverUrl)
    .useLegacyTransport(true)
    .tokenProvider(new OAuth2TokenProvider(tokenEndpoint, clientId, clientSecret, scope))
);
```

### Sending a different token on some requests [_token_provider_per_request]

An `Authorization` header set in the transport options takes precedence over the token provider. Use `bearerToken` to send a specific token on some requests, for example the token of a user on whose behalf the application calls {{es}}:

```java
esClient.withTransportOptions(o -> o.bearerToken(userToken))
    .search(s -> s.index("orders"), Order.class);
```

`bearerToken` fails with an `IllegalArgumentException` if the token is `null` or blank.

A different token provider can also be used on a subset of requests, for example one per tenant:

```java
ElasticsearchClient tenantClient = esClient
    .withTransportOptions(o -> o.tokenProvider(tenantTokenProvider));
```

`withTransportOptions` returns a new client that shares the connections of the original one.

### Using a token provider with an existing transport [_token_provider_existing_transport]

When the transport is created directly from a `RestClient`, the token provider is set in its transport options:

```java
RestClientTransport transport = new RestClientTransport(restClient, new JacksonJsonpMapper());

ElasticsearchClient esClient = new ElasticsearchClient(transport)
    .withTransportOptions(o -> o.tokenProvider(tokenProvider));
```

:::{note}
By default, the {{es}} JWT realm also requires a shared secret from the client, sent in the `ES-Client-Authentication` header. Set it with the other transport options:

```java
ElasticsearchClient esClient = ElasticsearchClient.of(b -> b
    .host(serverUrl)
    .useLegacyTransport(true)
    .tokenProvider(tokenProvider)
    .transportOptions(o -> o.addHeader("ES-Client-Authentication", "SharedSecret " + sharedSecret))
);
```
:::


