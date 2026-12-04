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

import co.elastic.clients.util.ObjectBuilder;

import javax.annotation.Nullable;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

/**
 * Container for all application-specific or request-specific options, including headers, query parameters and warning handlers.
 */
public interface TransportOptions {

    Collection<Map.Entry<String, String>> headers();

    Map<String, String> queryParameters();

    Function<List<String>, Boolean> onWarnings();

    /**
     * Replaces the bearer token in these options. This mutates options that may be shared by several clients and
     * cannot be used to set a token per request.
     * <p>
     * The {@code Authorization} header set by this method takes precedence over {@link #tokenProvider()}: once it
     * is called, the token provider is no longer used by these options.
     *
     * @deprecated use {@link Builder#tokenProvider(Supplier)} to rotate tokens, or {@link Builder#bearerToken(String)}
     * with {@code withTransportOptions} to set a token on a subset of requests.
     */
    @Deprecated
    void updateToken(String token);

    /**
     * A function called before each request to obtain the bearer token to send in the {@code Authorization} header,
     * or {@code null} if none is configured. Not called if these options already contain an {@code Authorization}
     * header.
     */
    @Nullable
    default Supplier<String> tokenProvider() {
        return null;
    }

    /**
     * If {@code true}, the response body in {@code TransportException.response().body()} is guaranteed to be
     * replayable (i.e. buffered), even if the original response was streamed. This allows inspecting the
     * response body in case of error.
     */
    boolean keepResponseBodyOnException();

    /**
     * Configuration for transport-level retries (I/O exceptions and configurable HTTP status codes).
     * Defaults to {@link RetryConfig#disabled()}, i.e. no retries.
     */
    default RetryConfig retryConfig() {
        return RetryConfig.disabled();
    }

    Builder toBuilder();

    default TransportOptions with(Consumer<Builder> fn) {
        Builder builder = toBuilder();
        fn.accept(builder);
        return builder.build();
    }

    interface Builder extends ObjectBuilder<TransportOptions> {

        Builder addHeader(String name, String value);

        Builder setHeader(String name, String value);

        Builder removeHeader(String name);

        Builder setParameter(String name, String value);

        Builder removeParameter(String name);

        Builder onWarnings(Function<List<String>, Boolean> listener);

        /**
         * Should the response body be buffered and made available in {@code TransportException.response().body()}?
         * This setting guarantees that the response body is buffered for inspection if parsing fails, even if originally
         * streamed by the http library.
         */
        Builder keepResponseBodyOnException(boolean value);

        /**
         * Set the configuration for transport-level retries.
         */
        default Builder retryConfig(RetryConfig config) {
            throw new UnsupportedOperationException("This implementation does not support setting a retry configuration");
        }

        /**
         * Convenience overload to configure transport-level retries with a builder lambda.
         */
        default Builder retryConfig(Consumer<RetryConfig.Builder> fn) {
            return retryConfig(RetryConfig.of(fn));
        }

        /**
         * Set a function that is called before each request to obtain the bearer token to send. The client does not
         * cache the result: the function is expected to return a cached token and refresh it when needed, as OAuth2
         * client libraries do. An {@code Authorization} header set in the options, for example with
         * {@link #bearerToken(String)}, takes precedence over the provider.
         * <p>
         * If the function throws an exception, the request fails with that exception and is not sent.
         */
        default Builder tokenProvider(@Nullable Supplier<String> provider) {
            throw new UnsupportedOperationException("This implementation does not support setting a token provider");
        }

        /**
         * Set the bearer token to send in the {@code Authorization} header. Typically used with
         * {@code withTransportOptions} to send a different token on a subset of requests.
         */
        default Builder bearerToken(String token) {
            return setHeader("Authorization", "Bearer " + token);
        }
    }
}
