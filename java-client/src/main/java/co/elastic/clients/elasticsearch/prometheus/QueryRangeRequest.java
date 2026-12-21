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

// typedef: prometheus.query_range.Request

/**
 * Run a PromQL range query.
 * <p>
 * Evaluate a PromQL expression over a time range and return matrix data. The
 * endpoint mirrors the Prometheus <code>/api/v1/query_range</code> endpoint.
 * <p>
 * GET requests send parameters in the query string. On Serverless and on
 * Elasticsearch 9.5.0 and later, POST requests send the same parameters as an
 * <code>application/x-www-form-urlencoded</code> body. Form-encoded POST
 * requests are accepted only on authenticated TLS connections. If you send the
 * same parameter in both the query string and the form body, the API returns
 * <code>400</code> with the standard Elasticsearch error body.
 * 
 * @see <a href="../doc-files/api-spec.html#prometheus.query_range.Request">API
 *      specification</a>
 */

public class QueryRangeRequest extends RequestBase {
	private final String end;

	@Nullable
	private final String index;

	@Nullable
	private final Integer limit;

	private final String query;

	private final String start;

	private final String step;

	@Nullable
	private final String timeout;

	// ---------------------------------------------------------------------------------------------

	private QueryRangeRequest(Builder builder) {

		this.end = ApiTypeHelper.requireNonNull(builder.end, this, "end");
		this.index = builder.index;
		this.limit = builder.limit;
		this.query = ApiTypeHelper.requireNonNull(builder.query, this, "query");
		this.start = ApiTypeHelper.requireNonNull(builder.start, this, "start");
		this.step = ApiTypeHelper.requireNonNull(builder.step, this, "step");
		this.timeout = builder.timeout;

	}

	public static QueryRangeRequest of(Function<Builder, ObjectBuilder<QueryRangeRequest>> fn) {
		return fn.apply(new Builder()).build();
	}

	/**
	 * Required - The end of the range, as an RFC 3339 timestamp or Unix time in
	 * seconds.
	 * <p>
	 * API name: {@code end}
	 */
	public final String end() {
		return this.end;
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
	 * Required - The start of the range, as an RFC 3339 timestamp or Unix time in
	 * seconds.
	 * <p>
	 * API name: {@code start}
	 */
	public final String start() {
		return this.start;
	}

	/**
	 * Required - The resolution between samples, as a number of seconds or a
	 * duration such as <code>30s</code> or <code>1h30m</code>. If
	 * <code>(end - start) / step</code> is greater than 11,000, or the division
	 * overflows, the response is <code>400</code> with <code>errorType</code>
	 * <code>bad_data</code>.
	 * <p>
	 * API name: {@code step}
	 */
	public final String step() {
		return this.step;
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
	 * Builder for {@link QueryRangeRequest}.
	 */

	public static class Builder extends RequestBase.AbstractBuilder<Builder>
			implements
				ObjectBuilder<QueryRangeRequest> {
		private String end;

		@Nullable
		private String index;

		@Nullable
		private Integer limit;

		private String query;

		private String start;

		private String step;

		@Nullable
		private String timeout;

		public Builder() {
		}
		private Builder(QueryRangeRequest instance) {
			this.end = instance.end;
			this.index = instance.index;
			this.limit = instance.limit;
			this.query = instance.query;
			this.start = instance.start;
			this.step = instance.step;
			this.timeout = instance.timeout;

		}
		/**
		 * Required - The end of the range, as an RFC 3339 timestamp or Unix time in
		 * seconds.
		 * <p>
		 * API name: {@code end}
		 */
		public final Builder end(String value) {
			this.end = value;
			return this;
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
		 * Required - The start of the range, as an RFC 3339 timestamp or Unix time in
		 * seconds.
		 * <p>
		 * API name: {@code start}
		 */
		public final Builder start(String value) {
			this.start = value;
			return this;
		}

		/**
		 * Required - The resolution between samples, as a number of seconds or a
		 * duration such as <code>30s</code> or <code>1h30m</code>. If
		 * <code>(end - start) / step</code> is greater than 11,000, or the division
		 * overflows, the response is <code>400</code> with <code>errorType</code>
		 * <code>bad_data</code>.
		 * <p>
		 * API name: {@code step}
		 */
		public final Builder step(String value) {
			this.step = value;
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
		 * Builds a {@link QueryRangeRequest}.
		 *
		 * @throws NullPointerException
		 *             if some of the required fields are null.
		 */
		public QueryRangeRequest build() {
			_checkSingleUse();

			return new QueryRangeRequest(this);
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
	 * Endpoint "{@code prometheus.query_range}".
	 */
	public static final Endpoint<QueryRangeRequest, QueryRangeResponse, ErrorResponse> _ENDPOINT = new SimpleEndpoint<>(
			"es/prometheus.query_range",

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
					buf.append("/query_range");
					return buf.toString();
				}
				if (propsSet == (_index)) {
					StringBuilder buf = new StringBuilder();
					buf.append("/_prometheus");
					buf.append("/");
					SimpleEndpoint.pathEncode(request.index, buf);
					buf.append("/api");
					buf.append("/v1");
					buf.append("/query_range");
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
				params.put("start", request.start);
				if (request.limit != null) {
					params.put("limit", String.valueOf(request.limit));
				}
				params.put("end", request.end);
				params.put("step", request.step);
				if (request.timeout != null) {
					params.put("timeout", request.timeout);
				}
				return params;

			}, SimpleEndpoint.emptyMap(), false, QueryRangeResponse._DESERIALIZER);
}
