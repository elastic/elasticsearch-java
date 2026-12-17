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

package co.elastic.clients.transport.rest5_client;

import co.elastic.clients.transport.RetryConfig;
import co.elastic.clients.transport.TransportOptions;
import co.elastic.clients.transport.Version;
import co.elastic.clients.transport.http.HeaderMap;
import co.elastic.clients.transport.rest5_client.low_level.RequestOptions;
import co.elastic.clients.transport.rest5_client.low_level.WarningsHandler;
import co.elastic.clients.util.LanguageRuntimeVersions;
import co.elastic.clients.util.VisibleForTesting;
import org.apache.hc.client5.http.impl.async.HttpAsyncClientBuilder;
import org.apache.hc.core5.util.VersionInfo;

import javax.annotation.Nullable;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class Rest5ClientOptions implements TransportOptions {

    private final RequestOptions options;

    boolean keepResponseBodyOnException;

    private final RetryConfig retryConfig;

    private final Supplier<String> tokenProvider;

    @VisibleForTesting
    static final String CLIENT_META_VALUE = getClientMeta();
    @VisibleForTesting
    static final String USER_AGENT_VALUE = getUserAgent();

    public static Rest5ClientOptions of(@Nullable TransportOptions options) {
        if (options == null) {
            return initialOptions();
        }

        if (options instanceof Rest5ClientOptions) {
            return (Rest5ClientOptions) options;
        }

        final Builder builder = new Builder(SafeResponseConsumer.DEFAULT_REQUEST_OPTIONS.toBuilder());
        options.headers().forEach(h -> builder.addHeader(h.getKey(), h.getValue()));
        options.queryParameters().forEach(builder::setParameter);
        builder.onWarnings(options.onWarnings());
        builder.keepResponseBodyOnException(options.keepResponseBodyOnException());
        builder.retryConfig(options.retryConfig());
        builder.tokenProvider(options.tokenProvider());
        return builder.build();
    }

    public Rest5ClientOptions(RequestOptions options, boolean keepResponseBodyOnException) {
        this(options, keepResponseBodyOnException, RetryConfig.disabled());
    }

    public Rest5ClientOptions(RequestOptions options, boolean keepResponseBodyOnException,
                              RetryConfig retryConfig) {
        this(options, keepResponseBodyOnException, retryConfig, null);
    }

    public Rest5ClientOptions(RequestOptions options, boolean keepResponseBodyOnException,
                              RetryConfig retryConfig, @Nullable Supplier<String> tokenProvider) {
        this.keepResponseBodyOnException = keepResponseBodyOnException;
        this.retryConfig = retryConfig == null ? RetryConfig.disabled() : retryConfig;
        this.tokenProvider = tokenProvider;
        this.options = addBuiltinHeaders(options.toBuilder()).build();
    }

    /**
     * Get the wrapped Rest Client request options
     */
    public RequestOptions restClientRequestOptions() {
        return this.options;
    }

    @Override
    public Collection<Map.Entry<String, String>> headers() {
        return options.getHeaders().stream()
            .map(h -> new AbstractMap.SimpleImmutableEntry<>(h.getName(), h.getValue()))
            .collect(Collectors.toList());
    }

    @Override
    public Map<String, String> queryParameters() {
        return options.getParameters();
    }

    /**
     * Called if there are warnings to determine if those warnings should fail the request.
     */
    @Override
    public Function<List<String>, Boolean> onWarnings() {
        final WarningsHandler handler = options.getWarningsHandler();
        if (handler == null) {
            return null;
        }

        return warnings -> options.getWarningsHandler().warningsShouldFailRequest(warnings);
    }

    @Override
    @Deprecated
    public void updateToken(String token) {
        options.updateToken(token);
    }

    @Override
    @Nullable
    public Supplier<String> tokenProvider() {
        return tokenProvider;
    }

    @Override
    public boolean keepResponseBodyOnException() {
        return this.keepResponseBodyOnException;
    }

    @Override
    public RetryConfig retryConfig() {
        return retryConfig;
    }

    @Override
    public Builder toBuilder() {
        Builder b = new Builder(options.toBuilder());
        b.keepResponseBodyOnException(keepResponseBodyOnException);
        b.retryConfig(retryConfig);
        b.tokenProvider(tokenProvider);
        return b;
    }

    public static class Builder implements TransportOptions.Builder {

        private RequestOptions.Builder builder;

        private boolean keepResponseBodyOnException;

        private RetryConfig retryConfig = RetryConfig.disabled();

        private Supplier<String> tokenProvider;

        public Builder(RequestOptions.Builder builder) {
            this.builder = builder;
        }

        /**
         * Get the wrapped Rest Client request options builder.
         */
        public RequestOptions.Builder restClientRequestOptionsBuilder() {
            return this.builder;
        }

        @Override
        public TransportOptions.Builder addHeader(String name, String value) {
            if (name.equalsIgnoreCase(HeaderMap.CLIENT_META)) {
                // Not overridable
                return this;
            }
            if (name.equalsIgnoreCase(HeaderMap.USER_AGENT)) {
                // We must remove our own user-agent from the options, or we'll end up with multiple values
                // for the header
                builder.removeHeader(HeaderMap.USER_AGENT);
            }
            builder.addHeader(name, value);
            return this;
        }

        @Override
        public TransportOptions.Builder setHeader(String name, String value) {
            if (name.equalsIgnoreCase(HeaderMap.CLIENT_META)) {
                // Not overridable
                return this;
            }
            builder.removeHeader(name).addHeader(name, value);
            return this;
        }

        @Override
        public TransportOptions.Builder removeHeader(String name) {
            builder.removeHeader(name);
            return this;
        }

        @Override
        public TransportOptions.Builder setParameter(String name, String value) {
            // Should be remove and add, but we can't remove.
            builder.addParameter(name, value);
            return this;
        }

        @Override
        public TransportOptions.Builder removeParameter(String name) {
            throw new UnsupportedOperationException("This implementation does not support removing " +
                "parameters");
        }

        /**
         * Called if there are warnings to determine if those warnings should fail the request.
         */
        @Override
        public TransportOptions.Builder onWarnings(Function<List<String>, Boolean> listener) {
            if (listener == null) {
                builder.setWarningsHandler(null);
            } else {
                builder.setWarningsHandler(w -> {
                    if (w != null && !w.isEmpty()) {
                        return listener.apply(w);
                    } else {
                        return false;
                    }
                });
            }

            return this;
        }

        @Override
        public TransportOptions.Builder keepResponseBodyOnException(boolean value) {
            this.keepResponseBodyOnException = value;
            return this;
        }

        @Override
        public TransportOptions.Builder retryConfig(RetryConfig config) {
            this.retryConfig = config == null ? RetryConfig.disabled() : config;
            return this;
        }

        @Override
        public TransportOptions.Builder tokenProvider(@Nullable Supplier<String> provider) {
            this.tokenProvider = provider;
            return this;
        }

        @Override
        public Rest5ClientOptions build() {
            return new Rest5ClientOptions(addBuiltinHeaders(builder).build(), keepResponseBodyOnException,
                retryConfig, tokenProvider);
        }
    }

    static Rest5ClientOptions initialOptions() {
        return new Rest5ClientOptions(SafeResponseConsumer.DEFAULT_REQUEST_OPTIONS, false);
    }

    private static RequestOptions.Builder addBuiltinHeaders(RequestOptions.Builder builder) {
        builder.removeHeader(HeaderMap.CLIENT_META);
        builder.addHeader(HeaderMap.CLIENT_META, CLIENT_META_VALUE);
        if (builder.getHeaders().stream().noneMatch(h -> h.getName().equalsIgnoreCase(HeaderMap.USER_AGENT))) {
            builder.addHeader(HeaderMap.USER_AGENT, USER_AGENT_VALUE);
        }
        if (builder.getHeaders().stream().noneMatch(h -> h.getName().equalsIgnoreCase(HeaderMap.ACCEPT))) {
            builder.addHeader(HeaderMap.ACCEPT, Rest5ClientTransport.JSON_CONTENT_TYPE);
        }

        return builder;
    }

    private static String getUserAgent() {
        return String.format(
            Locale.ROOT,
            "elastic-java/%s (Java/%s)",
            Version.VERSION == null ? "Unknown" : Version.VERSION.toString(),
            System.getProperty("java.version")
        );
    }

    private static String getClientMeta() {
        VersionInfo httpClientVersion = null;
        try {
            httpClientVersion = VersionInfo.loadVersionInfo(
                "org.apache.hc.core5",
                HttpAsyncClientBuilder.class.getClassLoader()
            );
        } catch (Exception e) {
            // Keep unknown
        }

        // Use a single 'p' suffix for all prerelease versions (snapshot, beta, etc).
        String metaVersion = Version.VERSION == null ? "" : Version.VERSION.toString();
        int dashPos = metaVersion.indexOf('-');
        if (dashPos > 0) {
            metaVersion = metaVersion.substring(0, dashPos) + "p";
        }

        // service, language, transport, followed by additional information
        return "es="
            + metaVersion
            + ",jv="
            + System.getProperty("java.specification.version")
            + ",t="
            + metaVersion
            + ",hl=2"
            + ",hc="
            + (httpClientVersion == null ? "" : httpClientVersion.getRelease())
            + LanguageRuntimeVersions.getRuntimeMetadata();
    }
}
