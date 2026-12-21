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

// typedef: prometheus.metadata.Request

/**
 * Get Prometheus metric metadata.
 * <p>
 * Get the type and unit of the metrics in time series data streams, over a
 * fixed 24-hour lookback. The <code>help</code> field is always an empty
 * string. The endpoint mirrors the Prometheus <code>/api/v1/metadata</code>
 * endpoint, without <code>match[]</code>, <code>start</code> and
 * <code>end</code>.
 * 
 * @see <a href="../doc-files/api-spec.html#prometheus.metadata.Request">API
 *      specification</a>
 */

public class MetadataRequest extends RequestBase {
	@Nullable
	private final String index;

	@Nullable
	private final Integer limit;

	@Nullable
	private final Integer limitPerMetric;

	@Nullable
	private final String metric;

	// ---------------------------------------------------------------------------------------------

	private MetadataRequest(Builder builder) {

		this.index = builder.index;
		this.limit = builder.limit;
		this.limitPerMetric = builder.limitPerMetric;
		this.metric = builder.metric;

	}

	public static MetadataRequest of(Function<Builder, ObjectBuilder<MetadataRequest>> fn) {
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
	 * The maximum number of distinct metrics to return. <code>0</code> means no
	 * limit from the request. The cluster can still truncate the response with the
	 * <code>esql.query.result_truncation_max_size</code> setting.
	 * <p>
	 * API name: {@code limit}
	 */
	@Nullable
	public final Integer limit() {
		return this.limit;
	}

	/**
	 * The maximum number of metadata entries to return for each metric.
	 * <code>0</code> means no limit from the request. The cluster can still
	 * truncate the response with the
	 * <code>esql.query.result_truncation_max_size</code> setting.
	 * <p>
	 * API name: {@code limit_per_metric}
	 */
	@Nullable
	public final Integer limitPerMetric() {
		return this.limitPerMetric;
	}

	/**
	 * Restricts the response to one metric name.
	 * <p>
	 * API name: {@code metric}
	 */
	@Nullable
	public final String metric() {
		return this.metric;
	}

	// ---------------------------------------------------------------------------------------------

	/**
	 * Builder for {@link MetadataRequest}.
	 */

	public static class Builder extends RequestBase.AbstractBuilder<Builder> implements ObjectBuilder<MetadataRequest> {
		@Nullable
		private String index;

		@Nullable
		private Integer limit;

		@Nullable
		private Integer limitPerMetric;

		@Nullable
		private String metric;

		public Builder() {
		}
		private Builder(MetadataRequest instance) {
			this.index = instance.index;
			this.limit = instance.limit;
			this.limitPerMetric = instance.limitPerMetric;
			this.metric = instance.metric;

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
		 * The maximum number of distinct metrics to return. <code>0</code> means no
		 * limit from the request. The cluster can still truncate the response with the
		 * <code>esql.query.result_truncation_max_size</code> setting.
		 * <p>
		 * API name: {@code limit}
		 */
		public final Builder limit(@Nullable Integer value) {
			this.limit = value;
			return this;
		}

		/**
		 * The maximum number of metadata entries to return for each metric.
		 * <code>0</code> means no limit from the request. The cluster can still
		 * truncate the response with the
		 * <code>esql.query.result_truncation_max_size</code> setting.
		 * <p>
		 * API name: {@code limit_per_metric}
		 */
		public final Builder limitPerMetric(@Nullable Integer value) {
			this.limitPerMetric = value;
			return this;
		}

		/**
		 * Restricts the response to one metric name.
		 * <p>
		 * API name: {@code metric}
		 */
		public final Builder metric(@Nullable String value) {
			this.metric = value;
			return this;
		}

		@Override
		protected Builder self() {
			return this;
		}

		/**
		 * Builds a {@link MetadataRequest}.
		 *
		 * @throws NullPointerException
		 *             if some of the required fields are null.
		 */
		public MetadataRequest build() {
			_checkSingleUse();

			return new MetadataRequest(this);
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
	 * Endpoint "{@code prometheus.metadata}".
	 */
	public static final Endpoint<MetadataRequest, MetadataResponse, ErrorResponse> _ENDPOINT = new SimpleEndpoint<>(
			"es/prometheus.metadata",

			// Request method
			request -> {
				return "GET";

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
					buf.append("/metadata");
					return buf.toString();
				}
				if (propsSet == (_index)) {
					StringBuilder buf = new StringBuilder();
					buf.append("/_prometheus");
					buf.append("/");
					SimpleEndpoint.pathEncode(request.index, buf);
					buf.append("/api");
					buf.append("/v1");
					buf.append("/metadata");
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
				if (request.metric != null) {
					params.put("metric", request.metric);
				}
				if (request.limit != null) {
					params.put("limit", String.valueOf(request.limit));
				}
				if (request.limitPerMetric != null) {
					params.put("limit_per_metric", String.valueOf(request.limitPerMetric));
				}
				return params;

			}, SimpleEndpoint.emptyMap(), false, MetadataResponse._DESERIALIZER);
}
