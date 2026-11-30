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
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;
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

// typedef: prometheus.series.Request

/**
 * Find Prometheus series.
 * <p>
 * Get the time series that match the given selectors. The endpoint mirrors the
 * Prometheus <code>/api/v1/series</code> endpoint.
 * <p>
 * GET requests send parameters in the query string. On Serverless and on
 * Elasticsearch 9.5.0 and later, POST requests send the same parameters as an
 * <code>application/x-www-form-urlencoded</code> body. Form-encoded POST
 * requests are accepted only on authenticated TLS connections. If you send the
 * same parameter in both the query string and the form body, the API returns
 * <code>400</code> with the standard Elasticsearch error body.
 * 
 * @see <a href="../doc-files/api-spec.html#prometheus.series.Request">API
 *      specification</a>
 */

public class SeriesRequest extends RequestBase {
	@Nullable
	private final String end;

	@Nullable
	private final String index;

	@Nullable
	private final Integer limit;

	private final List<String> match;

	@Nullable
	private final String start;

	// ---------------------------------------------------------------------------------------------

	private SeriesRequest(Builder builder) {

		this.end = builder.end;
		this.index = builder.index;
		this.limit = builder.limit;
		this.match = ApiTypeHelper.unmodifiableRequired(builder.match, this, "match");
		this.start = builder.start;

	}

	public static SeriesRequest of(Function<Builder, ObjectBuilder<SeriesRequest>> fn) {
		return fn.apply(new Builder()).build();
	}

	/**
	 * The end of the time range, as an RFC 3339 timestamp or Unix time in seconds.
	 * Defaults to the current time.
	 * <p>
	 * API name: {@code end}
	 */
	@Nullable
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
	 * the request. The cluster can still truncate the response with the
	 * <code>esql.query.result_truncation_max_size</code> setting.
	 * <p>
	 * API name: {@code limit}
	 */
	@Nullable
	public final Integer limit() {
		return this.limit;
	}

	/**
	 * Required - Repeated series selectors, for example
	 * <code>up{job=&quot;prometheus&quot;}</code>. At least one is required.
	 * <p>
	 * API name: {@code match[]}
	 */
	public final List<String> match() {
		return this.match;
	}

	/**
	 * The start of the time range, as an RFC 3339 timestamp or Unix time in
	 * seconds. Defaults to 24 hours before <code>end</code>.
	 * <p>
	 * API name: {@code start}
	 */
	@Nullable
	public final String start() {
		return this.start;
	}

	// ---------------------------------------------------------------------------------------------

	/**
	 * Builder for {@link SeriesRequest}.
	 */

	public static class Builder extends RequestBase.AbstractBuilder<Builder> implements ObjectBuilder<SeriesRequest> {
		@Nullable
		private String end;

		@Nullable
		private String index;

		@Nullable
		private Integer limit;

		private List<String> match;

		@Nullable
		private String start;

		public Builder() {
		}
		private Builder(SeriesRequest instance) {
			this.end = instance.end;
			this.index = instance.index;
			this.limit = instance.limit;
			this.match = instance.match;
			this.start = instance.start;

		}
		/**
		 * The end of the time range, as an RFC 3339 timestamp or Unix time in seconds.
		 * Defaults to the current time.
		 * <p>
		 * API name: {@code end}
		 */
		public final Builder end(@Nullable String value) {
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
		 * the request. The cluster can still truncate the response with the
		 * <code>esql.query.result_truncation_max_size</code> setting.
		 * <p>
		 * API name: {@code limit}
		 */
		public final Builder limit(@Nullable Integer value) {
			this.limit = value;
			return this;
		}

		/**
		 * Required - Repeated series selectors, for example
		 * <code>up{job=&quot;prometheus&quot;}</code>. At least one is required.
		 * <p>
		 * API name: {@code match[]}
		 * <p>
		 * Adds all elements of <code>list</code> to <code>match</code>.
		 */
		public final Builder match(List<String> list) {
			this.match = _listAddAll(this.match, list);
			return this;
		}

		/**
		 * Required - Repeated series selectors, for example
		 * <code>up{job=&quot;prometheus&quot;}</code>. At least one is required.
		 * <p>
		 * API name: {@code match[]}
		 * <p>
		 * Adds one or more values to <code>match</code>.
		 */
		public final Builder match(String value, String... values) {
			this.match = _listAdd(this.match, value, values);
			return this;
		}

		/**
		 * The start of the time range, as an RFC 3339 timestamp or Unix time in
		 * seconds. Defaults to 24 hours before <code>end</code>.
		 * <p>
		 * API name: {@code start}
		 */
		public final Builder start(@Nullable String value) {
			this.start = value;
			return this;
		}

		@Override
		protected Builder self() {
			return this;
		}

		/**
		 * Builds a {@link SeriesRequest}.
		 *
		 * @throws NullPointerException
		 *             if some of the required fields are null.
		 */
		public SeriesRequest build() {
			_checkSingleUse();

			return new SeriesRequest(this);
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
	 * Endpoint "{@code prometheus.series}".
	 */
	public static final Endpoint<SeriesRequest, SeriesResponse, ErrorResponse> _ENDPOINT = new SimpleEndpoint<>(
			"es/prometheus.series",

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
					buf.append("/series");
					return buf.toString();
				}
				if (propsSet == (_index)) {
					StringBuilder buf = new StringBuilder();
					buf.append("/_prometheus");
					buf.append("/");
					SimpleEndpoint.pathEncode(request.index, buf);
					buf.append("/api");
					buf.append("/v1");
					buf.append("/series");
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
				params.put("match[]",
						request.match.stream().map(v -> v).filter(Objects::nonNull).collect(Collectors.joining(",")));
				if (request.start != null) {
					params.put("start", request.start);
				}
				if (request.limit != null) {
					params.put("limit", String.valueOf(request.limit));
				}
				if (request.end != null) {
					params.put("end", request.end);
				}
				return params;

			}, SimpleEndpoint.emptyMap(), false, SeriesResponse._DESERIALIZER);
}
