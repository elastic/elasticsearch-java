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

// typedef: prometheus.label_values.Request

/**
 * Get Prometheus label values.
 * <p>
 * Get the sorted deduplicated values of one label on the matching time series.
 * Label names can use the OpenMetrics <code>U__</code> encoding for characters
 * that are not valid in Prometheus label names. An unknown label returns an
 * empty list. The endpoint mirrors the Prometheus
 * <code>/api/v1/label/{name}/values</code> endpoint.
 * 
 * @see <a href="../doc-files/api-spec.html#prometheus.label_values.Request">API
 *      specification</a>
 */

public class LabelValuesRequest extends RequestBase {
	@Nullable
	private final String end;

	@Nullable
	private final String index;

	@Nullable
	private final Integer limit;

	private final List<String> match;

	private final String name;

	@Nullable
	private final String start;

	// ---------------------------------------------------------------------------------------------

	private LabelValuesRequest(Builder builder) {

		this.end = builder.end;
		this.index = builder.index;
		this.limit = builder.limit;
		this.match = ApiTypeHelper.unmodifiable(builder.match);
		this.name = ApiTypeHelper.requireNonNull(builder.name, this, "name");
		this.start = builder.start;

	}

	public static LabelValuesRequest of(Function<Builder, ObjectBuilder<LabelValuesRequest>> fn) {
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
	 * The maximum number of label values to return. <code>0</code> means no limit
	 * from the request. The cluster can still truncate the response with the
	 * <code>esql.query.result_truncation_max_size</code> setting.
	 * <p>
	 * API name: {@code limit}
	 */
	@Nullable
	public final Integer limit() {
		return this.limit;
	}

	/**
	 * Repeated series selectors, for example
	 * <code>up{job=&quot;prometheus&quot;}</code>. If you omit all of them, every
	 * series in the time range is considered.
	 * <p>
	 * API name: {@code match[]}
	 */
	public final List<String> match() {
		return this.match;
	}

	/**
	 * Required - The name of the label.
	 * <p>
	 * API name: {@code name}
	 */
	public final String name() {
		return this.name;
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
	 * Builder for {@link LabelValuesRequest}.
	 */

	public static class Builder extends RequestBase.AbstractBuilder<Builder>
			implements
				ObjectBuilder<LabelValuesRequest> {
		@Nullable
		private String end;

		@Nullable
		private String index;

		@Nullable
		private Integer limit;

		@Nullable
		private List<String> match;

		private String name;

		@Nullable
		private String start;

		public Builder() {
		}
		private Builder(LabelValuesRequest instance) {
			this.end = instance.end;
			this.index = instance.index;
			this.limit = instance.limit;
			this.match = instance.match;
			this.name = instance.name;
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
		 * The maximum number of label values to return. <code>0</code> means no limit
		 * from the request. The cluster can still truncate the response with the
		 * <code>esql.query.result_truncation_max_size</code> setting.
		 * <p>
		 * API name: {@code limit}
		 */
		public final Builder limit(@Nullable Integer value) {
			this.limit = value;
			return this;
		}

		/**
		 * Repeated series selectors, for example
		 * <code>up{job=&quot;prometheus&quot;}</code>. If you omit all of them, every
		 * series in the time range is considered.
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
		 * Repeated series selectors, for example
		 * <code>up{job=&quot;prometheus&quot;}</code>. If you omit all of them, every
		 * series in the time range is considered.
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
		 * Required - The name of the label.
		 * <p>
		 * API name: {@code name}
		 */
		public final Builder name(String value) {
			this.name = value;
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
		 * Builds a {@link LabelValuesRequest}.
		 *
		 * @throws NullPointerException
		 *             if some of the required fields are null.
		 */
		public LabelValuesRequest build() {
			_checkSingleUse();

			return new LabelValuesRequest(this);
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
	 * Endpoint "{@code prometheus.label_values}".
	 */
	public static final Endpoint<LabelValuesRequest, LabelValuesResponse, ErrorResponse> _ENDPOINT = new SimpleEndpoint<>(
			"es/prometheus.label_values",

			// Request method
			request -> {
				return "GET";

			},

			// Request path
			request -> {
				final int _name = 1 << 0;
				final int _index = 1 << 1;

				int propsSet = 0;

				propsSet |= _name;
				if (request.index() != null)
					propsSet |= _index;

				if (propsSet == (_name)) {
					StringBuilder buf = new StringBuilder();
					buf.append("/_prometheus");
					buf.append("/api");
					buf.append("/v1");
					buf.append("/label");
					buf.append("/");
					SimpleEndpoint.pathEncode(request.name, buf);
					buf.append("/values");
					return buf.toString();
				}
				if (propsSet == (_index | _name)) {
					StringBuilder buf = new StringBuilder();
					buf.append("/_prometheus");
					buf.append("/");
					SimpleEndpoint.pathEncode(request.index, buf);
					buf.append("/api");
					buf.append("/v1");
					buf.append("/label");
					buf.append("/");
					SimpleEndpoint.pathEncode(request.name, buf);
					buf.append("/values");
					return buf.toString();
				}
				throw SimpleEndpoint.noPathTemplateFound("path");

			},

			// Path parameters
			request -> {
				Map<String, String> params = new HashMap<>();
				final int _name = 1 << 0;
				final int _index = 1 << 1;

				int propsSet = 0;

				propsSet |= _name;
				if (request.index() != null)
					propsSet |= _index;

				if (propsSet == (_name)) {
					params.put("name", request.name);
				}
				if (propsSet == (_index | _name)) {
					params.put("index", request.index);
					params.put("name", request.name);
				}
				return params;
			},

			// Request parameters
			request -> {
				Map<String, String> params = new HashMap<>();
				if (ApiTypeHelper.isDefined(request.match)) {
					params.put("match[]", request.match.stream().map(v -> v).filter(Objects::nonNull)
							.collect(Collectors.joining(",")));
				}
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

			}, SimpleEndpoint.emptyMap(), false, LabelValuesResponse._DESERIALIZER);
}
