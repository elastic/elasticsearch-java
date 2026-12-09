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

// typedef: prometheus.query_exemplars.Request

/**
 * Query Prometheus exemplars.
 * <p>
 * Get the exemplars of the series selected by a PromQL expression over a time
 * range. The endpoint mirrors the Prometheus
 * <code>/api/v1/query_exemplars</code> endpoint.
 * <p>
 * GET requests send parameters in the query string. POST requests send the same
 * parameters as an <code>application/x-www-form-urlencoded</code> body.
 * Form-encoded POST requests are accepted only on authenticated TLS
 * connections. If you send the same parameter in both the query string and the
 * form body, the API returns <code>400</code> with the standard Elasticsearch
 * error body.
 * 
 * @see <a href=
 *      "../doc-files/api-spec.html#prometheus.query_exemplars.Request">API
 *      specification</a>
 */

public class QueryExemplarsRequest extends RequestBase {
	private final String end;

	@Nullable
	private final String index;

	private final String query;

	private final String start;

	@Nullable
	private final String timeout;

	// ---------------------------------------------------------------------------------------------

	private QueryExemplarsRequest(Builder builder) {

		this.end = ApiTypeHelper.requireNonNull(builder.end, this, "end");
		this.index = builder.index;
		this.query = ApiTypeHelper.requireNonNull(builder.query, this, "query");
		this.start = ApiTypeHelper.requireNonNull(builder.start, this, "start");
		this.timeout = builder.timeout;

	}

	public static QueryExemplarsRequest of(Function<Builder, ObjectBuilder<QueryExemplarsRequest>> fn) {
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
	 * Required - The PromQL expression that selects the series.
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
	 * Builder for {@link QueryExemplarsRequest}.
	 */

	public static class Builder extends RequestBase.AbstractBuilder<Builder>
			implements
				ObjectBuilder<QueryExemplarsRequest> {
		private String end;

		@Nullable
		private String index;

		private String query;

		private String start;

		@Nullable
		private String timeout;

		public Builder() {
		}
		private Builder(QueryExemplarsRequest instance) {
			this.end = instance.end;
			this.index = instance.index;
			this.query = instance.query;
			this.start = instance.start;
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
		 * Required - The PromQL expression that selects the series.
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
		 * Builds a {@link QueryExemplarsRequest}.
		 *
		 * @throws NullPointerException
		 *             if some of the required fields are null.
		 */
		public QueryExemplarsRequest build() {
			_checkSingleUse();

			return new QueryExemplarsRequest(this);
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
	 * Endpoint "{@code prometheus.query_exemplars}".
	 */
	public static final Endpoint<QueryExemplarsRequest, QueryExemplarsResponse, ErrorResponse> _ENDPOINT = new SimpleEndpoint<>(
			"es/prometheus.query_exemplars",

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
					buf.append("/query_exemplars");
					return buf.toString();
				}
				if (propsSet == (_index)) {
					StringBuilder buf = new StringBuilder();
					buf.append("/_prometheus");
					buf.append("/");
					SimpleEndpoint.pathEncode(request.index, buf);
					buf.append("/api");
					buf.append("/v1");
					buf.append("/query_exemplars");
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
				params.put("end", request.end);
				if (request.timeout != null) {
					params.put("timeout", request.timeout);
				}
				return params;

			}, SimpleEndpoint.emptyMap(), false, QueryExemplarsResponse._DESERIALIZER);
}
