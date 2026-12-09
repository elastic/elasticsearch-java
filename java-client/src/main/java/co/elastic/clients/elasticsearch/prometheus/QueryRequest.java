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

package co.elastic.clients.elasticsearch.prometheus;

import co.elastic.clients.elasticsearch._types.ErrorResponse;
import co.elastic.clients.elasticsearch._types.RequestBase;
import co.elastic.clients.json.JsonpDeserializable;
import co.elastic.clients.json.JsonpDeserializer;
import co.elastic.clients.json.ObjectBuilderDeserializer;
import co.elastic.clients.json.ObjectDeserializer;
import co.elastic.clients.transport.Endpoint;
import co.elastic.clients.transport.endpoints.SimpleEndpoint;
import co.elastic.clients.util.ApiTypeHelper;
import co.elastic.clients.util.ObjectBuilder;
import jakarta.json.stream.JsonGenerator;
import java.lang.Integer;
import java.lang.String;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import javax.annotation.Nullable;

//----------------------------------------------------------------
//       THIS CODE IS GENERATED. MANUAL EDITS WILL BE LOST.
//----------------------------------------------------------------
//
// This code is generated from the Elasticsearch API specification
// at https://github.com/elastic/elasticsearch-specification
//
// Manual updates to this file will be lost when the code is
// re-generated.
//
// If you find a property that is missing or wrongly typed, please
// open an issue or a PR on the API specification repository.
//
//----------------------------------------------------------------

// typedef: prometheus.query.Request

/**
 * Run a PromQL instant query.
 * <p>
 * Evaluate a PromQL expression at a single instant and return vector data. The
 * endpoint mirrors the Prometheus <code>/api/v1/query</code> endpoint.
 * <p>
 * GET requests send parameters in the query string. On Serverless and on
 * Elasticsearch 9.5.0 and later, POST requests send the same parameters as an
 * <code>application/x-www-form-urlencoded</code> body. Form-encoded POST
 * requests are accepted only on authenticated TLS connections. If you send the
 * same parameter in both the query string and the form body, the API returns
 * <code>400</code> with the standard Elasticsearch error body.
 * 
 * @see <a href="../doc-files/api-spec.html#prometheus.query.Request">API
 *      specification</a>
 */

public class QueryRequest extends RequestBase {
	@Nullable
	private final String index;

	@Nullable
	private final Integer limit;

	private final String query;

	@Nullable
	private final String time;

	@Nullable
	private final String timeout;

	// ---------------------------------------------------------------------------------------------

	private QueryRequest(Builder builder) {

		this.index = builder.index;
		this.limit = builder.limit;
		this.query = ApiTypeHelper.requireNonNull(builder.query, this, "query");
		this.time = builder.time;
		this.timeout = builder.timeout;

	}

	public static QueryRequest of(Function<Builder, ObjectBuilder<QueryRequest>> fn) {
		return fn.apply(new Builder()).build();
	}

	/**
	 * An index expression that restricts which indices are considered, for example
	 * <code>metrics-generic.prometheus-*</code>. If you omit it, the default
	 * expression <code>metrics-*</code> is used. Only indices with
	 * <code>index.mode: time_series</code> are considered. An alias is accepted and
	 * index privileges are checked against that alias name.
	 * <p>
	 * API name: {@code index}
	 */
	@Nullable
	public final String index() {
		return this.index;
	}

	/**
	 * The maximum number of series to return. <code>0</code> means no limit from
	 * the request. The cluster can still truncate the response at
	 * <code>esql.query.timeseries_result_truncation_max_size</code>.
	 * <p>
	 * API name: {@code limit}
	 */
	@Nullable
	public final Integer limit() {
		return this.limit;
	}

	/**
	 * Required - The PromQL expression to evaluate.
	 * <p>
	 * API name: {@code query}
	 */
	public final String query() {
		return this.query;
	}

	/**
	 * The evaluation instant, as an RFC 3339 timestamp or Unix time in seconds.
	 * Defaults to the current time.
	 * <p>
	 * API name: {@code time}
	 */
	@Nullable
	public final String time() {
		return this.time;
	}

	/**
	 * The evaluation timeout, as a number of seconds or a duration such as
	 * <code>30s</code>. It must be positive: <code>0</code> is rejected with status
	 * code <code>400</code>. The default and the maximum are the
	 * <code>xpack.prometheus.query.timeout</code> cluster setting. A request can
	 * only lower that cap. Set the cluster setting to <code>-1</code> to remove the
	 * default and the maximum; a positive <code>timeout</code> is then uncapped.
	 * When the timeout elapses, the response is <code>503</code> with
	 * <code>errorType</code> <code>timeout</code>.
	 * <p>
	 * API name: {@code timeout}
	 */
	@Nullable
	public final String timeout() {
		return this.timeout;
	}

	// ---------------------------------------------------------------------------------------------

	/**
	 * Builder for {@link QueryRequest}.
	 */

	public static class Builder extends RequestBase.AbstractBuilder<Builder> implements ObjectBuilder<QueryRequest> {
		@Nullable
		private String index;

		@Nullable
		private Integer limit;

		private String query;

		@Nullable
		private String time;

		@Nullable
		private String timeout;

		public Builder() {
		}
		private Builder(QueryRequest instance) {
			this.index = instance.index;
			this.limit = instance.limit;
			this.query = instance.query;
			this.time = instance.time;
			this.timeout = instance.timeout;

		}
		/**
		 * An index expression that restricts which indices are considered, for example
		 * <code>metrics-generic.prometheus-*</code>. If you omit it, the default
		 * expression <code>metrics-*</code> is used. Only indices with
		 * <code>index.mode: time_series</code> are considered. An alias is accepted and
		 * index privileges are checked against that alias name.
		 * <p>
		 * API name: {@code index}
		 */
		public final Builder index(@Nullable String value) {
			this.index = value;
			return this;
		}

		/**
		 * The maximum number of series to return. <code>0</code> means no limit from
		 * the request. The cluster can still truncate the response at
		 * <code>esql.query.timeseries_result_truncation_max_size</code>.
		 * <p>
		 * API name: {@code limit}
		 */
		public final Builder limit(@Nullable Integer value) {
			this.limit = value;
			return this;
		}

		/**
		 * Required - The PromQL expression to evaluate.
		 * <p>
		 * API name: {@code query}
		 */
		public final Builder query(String value) {
			this.query = value;
			return this;
		}

		/**
		 * The evaluation instant, as an RFC 3339 timestamp or Unix time in seconds.
		 * Defaults to the current time.
		 * <p>
		 * API name: {@code time}
		 */
		public final Builder time(@Nullable String value) {
			this.time = value;
			return this;
		}

		/**
		 * The evaluation timeout, as a number of seconds or a duration such as
		 * <code>30s</code>. It must be positive: <code>0</code> is rejected with status
		 * code <code>400</code>. The default and the maximum are the
		 * <code>xpack.prometheus.query.timeout</code> cluster setting. A request can
		 * only lower that cap. Set the cluster setting to <code>-1</code> to remove the
		 * default and the maximum; a positive <code>timeout</code> is then uncapped.
		 * When the timeout elapses, the response is <code>503</code> with
		 * <code>errorType</code> <code>timeout</code>.
		 * <p>
		 * API name: {@code timeout}
		 */
		public final Builder timeout(@Nullable String value) {
			this.timeout = value;
			return this;
		}

		@Override
		protected Builder self() {
			return this;
		}

		/**
		 * Builds a {@link QueryRequest}.
		 *
		 * @throws NullPointerException
		 *             if some of the required fields are null.
		 */
		public QueryRequest build() {
			_checkSingleUse();

			return new QueryRequest(this);
		}
	}

	/**
	 * @return New {@link Builder} initialized with field values of this instance
	 */
	public Builder rebuild() {
		return new Builder(this);
	}
	// ---------------------------------------------------------------------------------------------

	/**
	 * Endpoint "{@code prometheus.query}".
	 */
	public static final Endpoint<QueryRequest, QueryResponse, ErrorResponse> _ENDPOINT = new SimpleEndpoint<>(
			"es/prometheus.query",

			// Request method
			request -> {
				return "POST";

			},

			// Request path
			request -> {
				final int _index = 1 << 0;

				int propsSet = 0;

				if (request.index() != null)
					propsSet |= _index;

				if (propsSet == 0) {
					StringBuilder buf = new StringBuilder();
					buf.append("/_prometheus");
					buf.append("/api");
					buf.append("/v1");
					buf.append("/query");
					return buf.toString();
				}
				if (propsSet == (_index)) {
					StringBuilder buf = new StringBuilder();
					buf.append("/_prometheus");
					buf.append("/");
					SimpleEndpoint.pathEncode(request.index, buf);
					buf.append("/api");
					buf.append("/v1");
					buf.append("/query");
					return buf.toString();
				}
				throw SimpleEndpoint.noPathTemplateFound("path");

			},

			// Path parameters
			request -> {
				Map<String, String> params = new HashMap<>();
				final int _index = 1 << 0;

				int propsSet = 0;

				if (request.index() != null)
					propsSet |= _index;

				if (propsSet == 0) {
				}
				if (propsSet == (_index)) {
					params.put("index", request.index);
				}
				return params;
			},

			// Request parameters
			request -> {
				Map<String, String> params = new HashMap<>();
				params.put("query", request.query);
				if (request.limit != null) {
					params.put("limit", String.valueOf(request.limit));
				}
				if (request.time != null) {
					params.put("time", request.time);
				}
				if (request.timeout != null) {
					params.put("timeout", request.timeout);
				}
				return params;

			}, SimpleEndpoint.emptyMap(), false, QueryResponse._DESERIALIZER);
}
