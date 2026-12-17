/*
 * Licensed to Elasticsearch B.V. under one or more contributor
 * license agreements. See the NOTICE file distributed with
 * this work for additional information regarding copyright
 * ownership. Elasticsearch B.V. licenses this file to you under
 * the Apache License, Version 2.0 (the "License"); you may
 * not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing,
 * software distributed under the License is distributed on an
 * "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
 * KIND, either express or implied.  See the License for the
 * specific language governing permissions and limitations
 * under the License.
 */

package co.elastic.clients.transport;

import co.elastic.clients.elasticsearch.ElasticsearchAsyncClient;
import co.elastic.clients.elasticsearch.ElasticsearchClient;
import co.elastic.clients.elasticsearch._helpers.bulk.BulkIngester;
import co.elastic.clients.transport.rest5_client.Rest5ClientOptions;
import co.elastic.clients.transport.rest_client.RestClientOptions;
import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletionException;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Supplier;

public class TokenProviderTest extends Assertions {

    private HttpServer server;
    private String url;
    // Authorization header values received by the server, one entry per request
    private final List<List<String>> authHeaders = new CopyOnWriteArrayList<>();
    // Number of upcoming requests to "/" that get a retryable 503 response
    private final AtomicInteger failuresLeft = new AtomicInteger();

    @BeforeEach
    public void startServer() throws Exception {
        server = HttpServer.create(new InetSocketAddress(InetAddress.getLoopbackAddress(), 0), 0);

        server.createContext("/", exchange -> {
            authHeaders.add(exchange.getRequestHeaders().getOrDefault("Authorization", List.of()));
            exchange.getResponseHeaders().set("X-Elastic-Product", "Elasticsearch");
            exchange.sendResponseHeaders(failuresLeft.getAndDecrement() > 0 ? 503 : 200, -1);
            exchange.close();
        });

        server.createContext("/_bulk", exchange -> {
            authHeaders.add(exchange.getRequestHeaders().getOrDefault("Authorization", List.of()));
            exchange.getRequestBody().readAllBytes();
            byte[] body = "{\"errors\":false,\"took\":1,\"items\":[]}".getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().set("X-Elastic-Product", "Elasticsearch");
            exchange.getResponseHeaders().set("Content-Type", "application/json");
            exchange.sendResponseHeaders(200, body.length);
            exchange.getResponseBody().write(body);
            exchange.close();
        });

        server.start();
        url = "http://" + server.getAddress().getHostString() + ":" + server.getAddress().getPort();
    }

    @AfterEach
    public void stopServer() {
        server.stop(0);
    }

    private ElasticsearchClient client(boolean legacy, Supplier<String> provider) {
        return ElasticsearchClient.of(b -> b
            .host(url)
            .useLegacyTransport(legacy)
            .tokenProvider(provider)
        );
    }

    private ElasticsearchClient retryingClient(boolean legacy, Supplier<String> provider) {
        return ElasticsearchClient.of(b -> b
            .host(url)
            .useLegacyTransport(legacy)
            .tokenProvider(provider)
            .retryConfig(r -> r.backoffPolicy(BackoffPolicy.constantBackoff(1L, 1)))
        );
    }

    @Test
    public void providerIsCalledOnEveryRequest() throws Exception {
        for (boolean legacy : new boolean[]{false, true}) {
            authHeaders.clear();
            AtomicInteger calls = new AtomicInteger();

            try (ElasticsearchClient client = client(legacy, () -> "token-" + calls.incrementAndGet())) {
                assertTrue(client.ping().value());
                assertTrue(client.ping().value());
            }

            assertEquals(2, calls.get());
            assertEquals(List.of(List.of("Bearer token-1"), List.of("Bearer token-2")), authHeaders);
        }
    }

    @Test
    public void providerIsCalledOnEveryRetry() throws Exception {
        for (boolean legacy : new boolean[]{false, true}) {
            for (boolean async : new boolean[]{false, true}) {
                authHeaders.clear();
                failuresLeft.set(1);
                AtomicInteger calls = new AtomicInteger();

                try (ElasticsearchClient client = retryingClient(legacy, () -> "token-" + calls.incrementAndGet())) {
                    assertTrue(async ? asyncPing(client) : client.ping().value());
                }

                assertEquals(List.of(List.of("Bearer token-1"), List.of("Bearer token-2")), authHeaders);
            }
        }
    }

    @Test
    public void providerExceptionOnRetryFailsRequest() throws Exception {
        for (boolean legacy : new boolean[]{false, true}) {
            authHeaders.clear();
            RuntimeException failure = new RuntimeException("IdP unavailable");
            AtomicInteger calls = new AtomicInteger();
            Supplier<String> provider = () -> {
                if (calls.incrementAndGet() % 2 == 0) {
                    throw failure;
                }
                return "token";
            };

            try (ElasticsearchClient client = retryingClient(legacy, provider)) {
                failuresLeft.set(1);
                assertSame(failure, assertThrows(RuntimeException.class, client::ping));

                failuresLeft.set(1);
                CompletionException async = assertThrows(CompletionException.class, () -> asyncPing(client));
                assertSame(failure, async.getCause());
            }

            assertEquals(2, authHeaders.size());
        }
    }

    @Test
    public void bearerTokenRejectsEmptyToken() {
        List<TransportOptions.Builder> builders = List.of(
            new DefaultTransportOptions.Builder(),
            Rest5ClientOptions.of(DefaultTransportOptions.EMPTY).toBuilder(),
            RestClientOptions.of(DefaultTransportOptions.EMPTY).toBuilder()
        );
        for (TransportOptions.Builder builder : builders) {
            for (String token : new String[]{null, "", "  "}) {
                assertThrows(IllegalArgumentException.class, () -> builder.bearerToken(token));
            }
        }
    }

    @Test
    public void providerIsCalledOnAsyncRequests() throws Exception {
        for (boolean legacy : new boolean[]{false, true}) {
            authHeaders.clear();

            try (ElasticsearchClient client = client(legacy, () -> "async-token")) {
                assertTrue(asyncPing(client));
            }

            assertEquals(List.of(List.of("Bearer async-token")), authHeaders);
        }
    }

    @Test
    public void perRequestOverrideTakesPrecedence() throws Exception {
        for (boolean legacy : new boolean[]{false, true}) {
            authHeaders.clear();
            AtomicInteger calls = new AtomicInteger();

            try (ElasticsearchClient client = client(legacy, () -> "token-" + calls.incrementAndGet())) {
                ElasticsearchClient scoped = client.withTransportOptions(o -> o.bearerToken("user-token"));
                assertTrue(scoped.ping().value());
                assertTrue(client.ping().value());
            }

            assertEquals(1, calls.get());
            assertEquals(List.of(List.of("Bearer user-token"), List.of("Bearer token-1")), authHeaders);
        }
    }

    @Test
    public void providerCanBeReplacedPerRequest() throws Exception {
        for (boolean legacy : new boolean[]{false, true}) {
            authHeaders.clear();

            try (ElasticsearchClient client = client(legacy, () -> "default-token")) {
                ElasticsearchClient tenant = client.withTransportOptions(o -> o.tokenProvider(() -> "tenant-token"));
                assertTrue(tenant.ping().value());
            }

            assertEquals(List.of(List.of("Bearer tenant-token")), authHeaders);
        }
    }

    @Test
    public void providerExceptionFailsRequestWithoutSendingIt() throws Exception {
        for (boolean legacy : new boolean[]{false, true}) {
            authHeaders.clear();
            RuntimeException failure = new RuntimeException("IdP unavailable");

            try (ElasticsearchClient client = client(legacy, () -> { throw failure; })) {
                assertSame(failure, assertThrows(RuntimeException.class, client::ping));

                CompletionException async = assertThrows(CompletionException.class, () -> asyncPing(client));
                assertSame(failure, async.getCause());
            }

            assertTrue(authHeaders.isEmpty());
        }
    }

    @Test
    public void emptyTokenFailsRequest() throws Exception {
        for (boolean legacy : new boolean[]{false, true}) {
            for (String token : new String[]{null, "", "  "}) {
                authHeaders.clear();

                try (ElasticsearchClient client = client(legacy, () -> token)) {
                    assertThrows(IllegalStateException.class, client::ping);
                }

                assertTrue(authHeaders.isEmpty());
            }
        }
    }

    @Test
    public void bulkIngesterUsesProvider() throws Exception {
        for (boolean legacy : new boolean[]{false, true}) {
            authHeaders.clear();

            try (ElasticsearchClient client = client(legacy, () -> "bulk-token")) {
                try (BulkIngester<Void> ingester = BulkIngester.of(b -> b.client(client))) {
                    ingester.add(op -> op.index(i -> i.index("test").document(Map.of("foo", "bar"))));
                }
            }

            assertEquals(List.of(List.of("Bearer bulk-token")), authHeaders);
        }
    }

    @Test
    public void tokenProviderCannotBeCombinedWithOtherCredentials() {
        assertThrows(IllegalArgumentException.class, () -> new ElasticsearchTransportConfig.Builder()
            .host("http://example.com")
            .tokenProvider(() -> "token")
            .token("token")
            .build()
        );

        assertThrows(IllegalArgumentException.class, () -> new ElasticsearchTransportConfig.Builder()
            .host("http://example.com")
            .tokenProvider(() -> "token")
            .apiKey("api_key")
            .build()
        );

        assertThrows(IllegalArgumentException.class, () -> new ElasticsearchTransportConfig.Builder()
            .host("http://example.com")
            .tokenProvider(() -> "token")
            .usernameAndPassword("elastic", "changeme")
            .build()
        );

        assertThrows(IllegalArgumentException.class, () -> new ElasticsearchTransportConfig.Builder()
            .host("http://example.com")
            .tokenProvider(() -> "token")
            .transportOptions(o -> o.bearerToken("token"))
            .build()
        );

        assertThrows(IllegalArgumentException.class, () -> new ElasticsearchTransportConfig.Builder()
            .host("http://example.com")
            .transportOptions(o -> o.addHeader("authorization", "ApiKey key"))
            .tokenProvider(() -> "token")
            .build()
        );
    }

    @Test
    public void tokenProviderSurvivesOptionsConversion() {
        Supplier<String> provider = () -> "token";
        TransportOptions options = new DefaultTransportOptions.Builder().tokenProvider(provider).build();

        assertSame(provider, Rest5ClientOptions.of(options).tokenProvider());
        assertSame(provider, RestClientOptions.of(options).tokenProvider());
        assertSame(provider, options.toBuilder().build().tokenProvider());

        TransportOptions rest5 = Rest5ClientOptions.of(options);
        assertSame(provider, DefaultTransportOptions.of(rest5).tokenProvider());
        assertSame(provider, rest5.toBuilder().build().tokenProvider());

        TransportOptions legacy = RestClientOptions.of(options);
        assertSame(provider, legacy.toBuilder().build().tokenProvider());
    }

    private static boolean asyncPing(ElasticsearchClient client) {
        return new ElasticsearchAsyncClient(client._transport(), client._transportOptions()).ping().join().value();
    }
}
