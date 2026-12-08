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

import co.elastic.clients.elasticsearch._types.ElasticsearchException;
import co.elastic.clients.elasticsearch._types.ErrorResponse;
import co.elastic.clients.json.JsonpDeserializer;
import co.elastic.clients.json.JsonpMapper;
import co.elastic.clients.json.NdJsonpSerializable;
import co.elastic.clients.transport.endpoints.BinaryDataResponse;
import co.elastic.clients.transport.endpoints.BinaryEndpoint;
import co.elastic.clients.transport.endpoints.BooleanEndpoint;
import co.elastic.clients.transport.endpoints.BooleanResponse;
import co.elastic.clients.transport.endpoints.TextResponse;
import co.elastic.clients.transport.endpoints.TextEndpoint;
import co.elastic.clients.transport.http.HeaderMap;
import co.elastic.clients.transport.http.RepeatableBodyResponse;
import co.elastic.clients.transport.http.RetryingHttpClient;
import co.elastic.clients.transport.http.TransportHttpClient;
import co.elastic.clients.transport.instrumentation.Instrumentation;
import co.elastic.clients.transport.instrumentation.NoopInstrumentation;
import co.elastic.clients.transport.instrumentation.OpenTelemetryForElasticsearch;
import co.elastic.clients.util.ApiTypeHelper;
import co.elastic.clients.util.BinaryData;
import co.elastic.clients.util.ByteArrayBinaryData;
import co.elastic.clients.util.ContentType;
import co.elastic.clients.util.LanguageRuntimeVersions;
import co.elastic.clients.util.MissingRequiredPropertyException;
import co.elastic.clients.util.NoCopyByteArrayOutputStream;
import jakarta.json.JsonException;
import jakarta.json.stream.JsonGenerator;
import jakarta.json.stream.JsonParser;

import javax.annotation.Nullable;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

public abstract class ElasticsearchTransportBase implements ElasticsearchTransport {

    private static final String USER_AGENT_VALUE = getUserAgent();
    private static final String CLIENT_META_VALUE = getClientMeta();
    private static final String AUTHORIZATION = "Authorization";
    public static final String JSON_CONTENT_TYPE;

    static {
        if (Version.VERSION == null) {
            JSON_CONTENT_TYPE = ContentType.APPLICATION_JSON;
        } else {
            JSON_CONTENT_TYPE =
                "application/vnd.elasticsearch+json; compatible-with=" +
                    Version.VERSION.major();
        }
    }

    protected final TransportHttpClient httpClient;
    // Single retry wrapper, shared by every request that uses retries (whether configured on the client or per
    // request) and reading the effective RetryConfig from each call's TransportOptions.
    private volatile RetryingHttpClient retryingHttpClient;
    private boolean closed;
    protected final Instrumentation instrumentation;
    protected final JsonpMapper mapper;
    protected final TransportOptions transportOptions;

    public ElasticsearchTransportBase(TransportHttpClient httpClient, TransportOptions options,
                                      JsonpMapper jsonpMapper) {
        this(httpClient, options, jsonpMapper, null);
    }

    public ElasticsearchTransportBase(
        TransportHttpClient httpClient,
        TransportOptions options,
        JsonpMapper jsonpMapper,
        @Nullable Instrumentation instrumentation
    ) {
        this.mapper = jsonpMapper;
        this.httpClient = httpClient;
        this.transportOptions = httpClient.createOptions(options);

        // If no instrumentation is provided, fallback to OpenTelemetry and ultimately noop
        if (instrumentation == null) {
            instrumentation = OpenTelemetryForElasticsearch.getDefault();
        }
        if (instrumentation == null) {
            instrumentation = NoopInstrumentation.INSTANCE;
        }
        this.instrumentation = instrumentation;
    }

    /** INTERNAL, used only for tests. */
    protected ElasticsearchTransportBase cloneWith(
        @Nullable TransportOptions options,
        @Nullable JsonpMapper mapper,
        @Nullable Instrumentation instrumentation
    ) {
        throw new UnsupportedOperationException();
    }

    @Override
    public void close() throws IOException {
        // The retry wrapper, if it was ever created, owns the delegate and the retry scheduler, so closing it
        // also closes httpClient and shuts down the scheduler. Otherwise close httpClient directly.
        RetryingHttpClient retrying;
        synchronized (this) {
            closed = true;
            retrying = retryingHttpClient;
        }
        if (retrying != null) {
            retrying.close();
        } else {
            httpClient.close();
        }
    }

    @Override
    public final JsonpMapper jsonpMapper() {
        return mapper;
    }

    @Override
    public final TransportOptions options() {
        return transportOptions;
    }

    public TransportHttpClient httpClient() {
        return httpClient;
    }

    // Returns the shared retry wrapper when a request uses retries, the bare http client otherwise.
    // Clients that never retry will never walk the retry path.
    private TransportHttpClient httpClientFor(TransportOptions options) {
        RetryConfig retryConfig = options.retryConfig();
        if (retryConfig == null || !retryConfig.isEnabled()) {
            return httpClient;
        }
        // If the user supplied a client that already retries, don't wrap it a second time.
        if (httpClient instanceof RetryingHttpClient) {
            return httpClient;
        }
        return retryingHttpClient();
    }

    private RetryingHttpClient retryingHttpClient() {
        RetryingHttpClient client = retryingHttpClient;
        if (client == null) {
            synchronized (this) {
                if (closed) {
                    throw new IllegalStateException("Transport has been closed");
                }
                client = retryingHttpClient;
                if (client == null) {
                    client = new RetryingHttpClient(httpClient);
                    retryingHttpClient = client;
                }
            }
        }
        return client;
    }

    @Override
    public final <RequestT, ResponseT, ErrorT> ResponseT performRequest(
        RequestT request,
        Endpoint<RequestT, ResponseT, ErrorT> endpoint,
        @Nullable TransportOptions options
    ) throws IOException {
        try (Instrumentation.Context ctx = instrumentation.newContext(request, endpoint)) {
            // HTTP client span is parented to the logical Elasticsearch request span
            try (Instrumentation.ThreadScope ts = ctx.makeCurrent()) {

                TransportOptions opts = options == null ? transportOptions : options;
                TransportHttpClient.Request req = withProvidedToken(prepareTransportRequest(request, endpoint), opts);
                ctx.beforeSendingHttpRequest(req, options);

                TransportHttpClient.Response resp = httpClientFor(opts).performRequest(endpoint.id(), null, req, opts);
                ctx.afterReceivingHttpResponse(resp);

                ResponseT apiResponse = getApiResponse(resp, endpoint);
                ctx.afterDecodingApiResponse(apiResponse);

                return apiResponse;
            } catch (Throwable throwable) {
                ctx.recordException(throwable);
                throw throwable;
            }
        }
    }

    @Override
    public final <RequestT, ResponseT, ErrorT> CompletableFuture<ResponseT> performRequestAsync(
        RequestT request,
        Endpoint<RequestT, ResponseT, ErrorT> endpoint,
        @Nullable TransportOptions options
    ) {
        Instrumentation.Context ctx = instrumentation.newContext(request, endpoint);

        TransportOptions opts = options == null ? transportOptions : options;
        // Propagate required property checks to the thread that will decode the response
        boolean disableRequiredChecks = ApiTypeHelper.requiredPropertiesCheckDisabled();

        CompletableFuture<TransportHttpClient.Response> clientFuture;
        // HTTP client span is parented to the logical Elasticsearch request span
        try (Instrumentation.ThreadScope ts = ctx.makeCurrent()) {
            TransportHttpClient.Request clientReq = withProvidedToken(prepareTransportRequest(request, endpoint), opts);
            ctx.beforeSendingHttpRequest(clientReq, options);

            clientFuture = httpClientFor(opts).performRequestAsync(endpoint.id(), null, clientReq, opts);
        } catch (Exception e) {
            // Terminate early
            ctx.recordException(e);
            ctx.close();
            CompletableFuture<ResponseT> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }

        // Cancelling the result will cancel the upstream future created by the http client, allowing to
        // stop in-flight requests
        CompletableFuture<ResponseT> future = new CompletableFuture<ResponseT>() {
            @Override
            public boolean cancel(boolean mayInterruptIfRunning) {
                boolean cancelled = super.cancel(mayInterruptIfRunning);
                if (cancelled) {
                    clientFuture.cancel(mayInterruptIfRunning);
                }
                return cancelled;
            }
        };

        clientFuture.handle((clientResp, thr) -> {
            try (Instrumentation.ThreadScope ts = ctx.makeCurrent()) {
                if (thr != null) {
                    // Exception executing the http request
                    ctx.recordException(thr);
                    ctx.close();
                    future.completeExceptionally(thr);

                } else {
                    try (ApiTypeHelper.DisabledChecksHandle h =
                             ApiTypeHelper.DANGEROUS_disableRequiredPropertiesCheck(disableRequiredChecks)) {
                        ctx.afterReceivingHttpResponse(clientResp);
                        ResponseT response = getApiResponse(clientResp, endpoint);
                        ctx.afterDecodingApiResponse(response);
                        future.complete(response);

                    } catch (Throwable e) {
                        ctx.recordException(e);
                        future.completeExceptionally(e);
                    } finally {
                        ctx.close();
                    }
                }
            }
            return null;
        });

        return future;
    }

    private static TransportHttpClient.Request withProvidedToken(TransportHttpClient.Request req, TransportOptions options) {
        Supplier<String> provider = options.tokenProvider();
        if (provider == null) {
            return req;
        }
        for (Map.Entry<String, String> header : options.headers()) {
            if (AUTHORIZATION.equalsIgnoreCase(header.getKey())) {
                return req;
            }
        }

        String token = provider.get();
        if (token == null || token.isBlank()) {
            throw new IllegalStateException("Token provider returned no token");
        }

        // prepareTransportRequest may return a static HeaderMap shared by all requests: never mutate it
        HeaderMap headers = new HeaderMap(req.headers());
        headers.put(AUTHORIZATION, "Bearer " + token);
        return new TransportHttpClient.Request(req.method(), req.path(), req.queryParams(), headers, req.body());
    }

    private <RequestT, ResponseT, ErrorT> TransportHttpClient.Request prepareTransportRequest(
        RequestT request,
        Endpoint<RequestT, ResponseT, ErrorT> endpoint
    ) throws IOException {
        String method = endpoint.method(request);
        String path = endpoint.requestUrl(request);
        Map<String, String> params = endpoint.queryParameters(request);

        List<ByteBuffer> bodyBuffers = null;
        // Setting the Content-type header for all requests, even the ones without body.
        // This is a workaround for a bug with server version 9.1.2 and http2, where
        // http2 stream requests are considered not to have a body. So if the client doesn't always send
        // the Content-type header, empty body requests will fail with the above-described conditions.
        HeaderMap headers = JsonContentTypeHeaders;

        Object body = endpoint.body(request);
        if (body != null) {
            // Request has a body
            if (body instanceof NdJsonpSerializable) {
                bodyBuffers = new ArrayList<>();
                collectNdJsonLines(bodyBuffers, (NdJsonpSerializable) request);
            } else if (body instanceof BinaryData) {
                BinaryData data = (BinaryData) body;

                // ES expects the Accept and Content-Type headers to be consistent.
                String dataContentType = data.contentType();
                if (!ContentType.APPLICATION_JSON.equals(dataContentType)) {
                    headers = new HeaderMap(DefaultHeaders);
                    headers.put(HeaderMap.CONTENT_TYPE, dataContentType);
                }
                bodyBuffers = Collections.singletonList(data.asByteBuffer());

            } else {
                NoCopyByteArrayOutputStream baos = new NoCopyByteArrayOutputStream();
                JsonGenerator generator = mapper.jsonProvider().createGenerator(baos);
                mapper.serialize(body, generator);

                // Some generators (e.g. Parsson) throw an exception if we close a generator
                // that hasn't received any event. In that case, we ignore the exception
                RuntimeException closeException = null;
                try {
                    generator.close();
                } catch (RuntimeException e) {
                    closeException = e;
                }

                if (baos.size() > 0) {
                    if (closeException != null) {
                        // We got some content and close failed
                        throw closeException;
                    }
                    bodyBuffers = Collections.singletonList(baos.asByteBuffer());
                    headers = JsonContentTypeHeaders;
                }
            }
        }

        return new TransportHttpClient.Request(method, path, params, headers, bodyBuffers);
    }

    private static final HeaderMap JsonContentTypeHeaders = new HeaderMap();
    private static final HeaderMap DefaultHeaders = new HeaderMap();

    static {
        addStandardHeaders(DefaultHeaders);
        addStandardHeaders(JsonContentTypeHeaders);
        JsonContentTypeHeaders.put(HeaderMap.CONTENT_TYPE, JSON_CONTENT_TYPE);
    }

    private static final ByteBuffer NdJsonSeparator = ByteBuffer.wrap("\n".getBytes(StandardCharsets.UTF_8));

    private void collectNdJsonLines(List<ByteBuffer> lines, NdJsonpSerializable value) throws IOException {
        Iterator<?> values = value._serializables();
        while (values.hasNext()) {
            Object item = values.next();
            if (item == null) {
                // Skip
            } else if (item instanceof NdJsonpSerializable && item != value) { // do not recurse on the
                // item itself
                collectNdJsonLines(lines, (NdJsonpSerializable) item);
            } else {
                // TODO: items that aren't already BinaryData could be serialized to ByteBuffers lazily
                // to reduce the number of buffers to keep in memory
                lines.add(BinaryData.of(item, this.mapper).asByteBuffer());
                // Body readers may move the buffer's position: never expose the shared instance
                lines.add(NdJsonSeparator.duplicate());
            }
        }
    }

    private <ResponseT, ErrorT> ResponseT getApiResponse(
        TransportHttpClient.Response clientResp,
        Endpoint<?, ResponseT, ErrorT> endpoint
    ) throws IOException {

        int statusCode = clientResp.statusCode();

        if (options().keepResponseBodyOnException()) {
            clientResp = RepeatableBodyResponse.of(clientResp);
        }
        try {
            if (statusCode == 200) {
                checkProductHeader(clientResp, endpoint);
            }

            if (endpoint.isError(statusCode)) {

                JsonpDeserializer<ErrorT> errorDeserializer = endpoint.errorDeserializer(statusCode);
                if (errorDeserializer == null) {
                    throw new TransportException(
                        clientResp,
                        "Request failed with status code '" + statusCode + "'",
                        endpoint.id()
                    );
                }

                BinaryData entity = clientResp.body();
                if (entity == null) {
                    throw new TransportException(
                        clientResp,
                        "Expecting a response body, but none was sent",
                        endpoint.id()
                    );
                }

                checkJsonContentType(entity.contentType(), clientResp, endpoint);

                // We may have to replay it.
                if (!entity.isRepeatable()) {
                    entity = new ByteArrayBinaryData(entity);
                }

                try (InputStream content = entity.asInputStream()) {
                    try (JsonParser parser = mapper.jsonProvider().createParser(content)) {
                        ErrorT error = errorDeserializer.deserialize(parser, mapper);
                        // TODO: have the endpoint provide the exception constructor
                        throw new ElasticsearchException(endpoint.id(), (ErrorResponse) error, clientResp);
                    }
                } catch (JsonException | MissingRequiredPropertyException errorEx) {
                    // Could not decode exception, try the response type
                    try {
                        ResponseT response = decodeTransportResponse(statusCode, entity, clientResp,
                            endpoint);
                        return response;
                    } catch (Exception respEx) {
                        // No better luck: throw the original error decoding exception
                        throw new TransportException(
                            clientResp,
                            "Failed to decode error response, check exception cause for additional details",
                            endpoint.id(),
                            errorEx
                        );
                    }
                }
            } else {
                return decodeTransportResponse(statusCode, clientResp.body(), clientResp, endpoint);
            }


        } finally {
            // Consume the entity unless this is a successful binary endpoint, where the user must consume
            // the entity
            if (!(endpoint instanceof BinaryEndpoint && !endpoint.isError(statusCode))) {
                clientResp.close();
            }
        }
    }

    private <ResponseT> ResponseT decodeTransportResponse(
        int statusCode, @Nullable BinaryData entity, TransportHttpClient.Response clientResp, Endpoint<?,
        ResponseT, ?> endpoint
    ) throws IOException {

        if (endpoint instanceof JsonEndpoint) {

            @SuppressWarnings("unchecked")
            JsonEndpoint<?, ResponseT, ?> jsonEndpoint = (JsonEndpoint<?, ResponseT, ?>) endpoint;
            // Successful response
            ResponseT response = null;
            JsonpDeserializer<ResponseT> responseParser = jsonEndpoint.responseDeserializer();
            if (responseParser != null) {
                // Expecting a body
                if (entity == null) {
                    throw new TransportException(
                        clientResp,
                        "Expecting a response body, but none was sent",
                        endpoint.id()
                    );
                }
                checkJsonContentType(entity.contentType(), clientResp, endpoint);
                try (
                    InputStream content = entity.asInputStream();
                    JsonParser parser = mapper.jsonProvider().createParser(content)
                ) {
                    response = responseParser.deserialize(parser, mapper);
                } catch (Exception e) {
                    throw new TransportException(
                        clientResp,
                        "Failed to decode response",
                        endpoint.id(),
                        e
                    );
                }
            }
            return response;

        } else if (endpoint instanceof BooleanEndpoint<?> bep) {

            @SuppressWarnings("unchecked")
            ResponseT response = (ResponseT) new BooleanResponse(bep.getResult(statusCode));
            return response;


        } else if (endpoint instanceof TextEndpoint) {
            // Expecting a body
            if (entity == null) {
                throw new TransportException(
                    clientResp,
                    "Expecting a response body, but none was sent",
                    endpoint.id()
                );
            }
            checkTextContentType(entity.contentType(), clientResp, endpoint);
            try ( InputStream content = entity.asInputStream()) {
                String textResponse = new String(content.readAllBytes(), StandardCharsets.UTF_8);
                @SuppressWarnings("unchecked")
                ResponseT response = (ResponseT) new TextResponse(textResponse);
                return response;
            } catch (Exception e) {
                throw new TransportException(
                    clientResp,
                    "Failed to decode text response",
                    endpoint.id(),
                    e
                );
            }

        } else if (endpoint instanceof BinaryEndpoint) {
            @SuppressWarnings("unchecked")
            ResponseT response = (ResponseT) new BinaryDataResponse(entity);
            return response;

        } else {
            throw new TransportException(
                clientResp,
                "Unhandled endpoint type: '" + endpoint.getClass().getName() + "'", endpoint.id()
            );
        }
    }

    // Endpoints that (incorrectly) do not return the Elastic product header
    private static final Set<String> endpointsMissingProductHeader = new HashSet<>(Arrays.asList(
        "es/snapshot.create" // #74 / elastic/elasticsearch#82358
    ));

    private void checkProductHeader(TransportHttpClient.Response clientResp, Endpoint<?, ?, ?> endpoint) throws IOException {
        String header = clientResp.header("X-Elastic-Product");
        if (header == null) {
            if (endpointsMissingProductHeader.contains(endpoint.id())) {
                return;
            }
            throw new TransportException(
                clientResp,
                "Missing [X-Elastic-Product] header. Please check that you are connecting to an " +
                    "Elasticsearch "
                    + "instance, and that any networking filters are preserving that header.",
                endpoint.id()
            );
        }

        if (!"Elasticsearch".equals(header)) {
            throw new TransportException(
                clientResp,
                "Invalid value '" + header + "' for 'X-Elastic-Product' header.",
                endpoint.id()
            );
        }
    }

    private void checkJsonContentType(
        String contentType, TransportHttpClient.Response clientResp, Endpoint<?, ?, ?> endpoint
    ) throws IOException {
        if (contentType == null) {
            throw new TransportException(clientResp, "Response has no content-type", endpoint.id());
        }

        if (contentType.startsWith("application/json") || contentType.startsWith("application/vnd" +
            ".elasticsearch+json")) {
            return;
        }

        throw new TransportException(clientResp,
            "Expecting JSON data but response content-type is: " + contentType, endpoint.id());
    }

    private void checkTextContentType(
        String contentType, TransportHttpClient.Response clientResp, Endpoint<?, ?, ?> endpoint
    ) throws IOException {
        if (contentType == null) {
            throw new TransportException(clientResp, "Response has no content-type", endpoint.id());
        }

        if (contentType.startsWith("text/plain")) {
            return;
        }

        throw new TransportException(clientResp,
            "Expecting text data but response content-type is: " + contentType, endpoint.id());
    }

    private static void addStandardHeaders(HeaderMap headers) {
        headers.put(HeaderMap.USER_AGENT, USER_AGENT_VALUE);
        headers.put(HeaderMap.CLIENT_META, CLIENT_META_VALUE);
        headers.put(HeaderMap.ACCEPT, JSON_CONTENT_TYPE);
    }

    private static String getUserAgent() {
        return String.format(
            Locale.ROOT,
            "elastic-java/%s (Java/%s)",
            Version.VERSION == null ? "Unknown" : Version.VERSION.toString(),
            System.getProperty("java.version")
        );
    }

    // visible for testing
    static String getClientMeta() {
        String flavorKey;
        String transportVersion;

        flavorKey = "es=";
        transportVersion = VersionInfo.VERSION;

        // service, language, transport, followed by additional information
        return flavorKey
            + VersionInfo.VERSION
            + ",jv="
            + System.getProperty("java.specification.version")
            + ",t="
            + transportVersion
            + ",hl=2"
            + LanguageRuntimeVersions.getRuntimeMetadata();
    }
}
