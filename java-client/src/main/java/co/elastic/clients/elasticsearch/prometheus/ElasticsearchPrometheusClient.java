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

import co.elastic.clients.ApiClient;
import co.elastic.clients.elasticsearch._types.ElasticsearchException;
import co.elastic.clients.elasticsearch._types.ErrorResponse;
import co.elastic.clients.transport.ElasticsearchTransport;
import co.elastic.clients.transport.Endpoint;
import co.elastic.clients.transport.JsonEndpoint;
import co.elastic.clients.transport.Transport;
import co.elastic.clients.transport.TransportOptions;
import co.elastic.clients.util.ObjectBuilder;
import java.io.IOException;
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

/**
 * Client for the prometheus namespace.
 */
public class ElasticsearchPrometheusClient extends ApiClient<ElasticsearchTransport, ElasticsearchPrometheusClient> {

	public ElasticsearchPrometheusClient(ElasticsearchTransport transport) {
		super(transport, null);
	}

	public ElasticsearchPrometheusClient(ElasticsearchTransport transport,
			@Nullable TransportOptions transportOptions) {
		super(transport, transportOptions);
	}

	@Override
	public ElasticsearchPrometheusClient withTransportOptions(@Nullable TransportOptions transportOptions) {
		return new ElasticsearchPrometheusClient(this.transport, transportOptions);
	}

	// ----- Endpoint: prometheus.label_values

	/**
	 * Get Prometheus label values.
	 * <p>
	 * Get the sorted deduplicated values of one label on the matching time series.
	 * Label names can use the OpenMetrics <code>U__</code> encoding for characters
	 * that are not valid in Prometheus label names. An unknown label returns an
	 * empty list. The endpoint mirrors the Prometheus
	 * <code>/api/v1/label/{name}/values</code> endpoint.
	 * 
	 * @see <a href=
	 *      "https://www.elastic.co/docs/api/doc/elasticsearch/operation/operation-prometheus-label-values">Documentation
	 *      on elastic.co</a>
	 */

	public LabelValuesResponse labelValues(LabelValuesRequest request) throws IOException, ElasticsearchException {
		@SuppressWarnings("unchecked")
		JsonEndpoint<LabelValuesRequest, LabelValuesResponse, ErrorResponse> endpoint = (JsonEndpoint<LabelValuesRequest, LabelValuesResponse, ErrorResponse>) LabelValuesRequest._ENDPOINT;

		return this.transport.performRequest(request, endpoint, this.transportOptions);
	}

	/**
	 * Get Prometheus label values.
	 * <p>
	 * Get the sorted deduplicated values of one label on the matching time series.
	 * Label names can use the OpenMetrics <code>U__</code> encoding for characters
	 * that are not valid in Prometheus label names. An unknown label returns an
	 * empty list. The endpoint mirrors the Prometheus
	 * <code>/api/v1/label/{name}/values</code> endpoint.
	 * 
	 * @param fn
	 *            a function that initializes a builder to create the
	 *            {@link LabelValuesRequest}
	 * @see <a href=
	 *      "https://www.elastic.co/docs/api/doc/elasticsearch/operation/operation-prometheus-label-values">Documentation
	 *      on elastic.co</a>
	 */

	public final LabelValuesResponse labelValues(
			Function<LabelValuesRequest.Builder, ObjectBuilder<LabelValuesRequest>> fn)
			throws IOException, ElasticsearchException {
		return labelValues(fn.apply(new LabelValuesRequest.Builder()).build());
	}

	// ----- Endpoint: prometheus.labels

	/**
	 * Get Prometheus label names.
	 * <p>
	 * Get the sorted names of the labels present on the matching time series. The
	 * endpoint mirrors the Prometheus <code>/api/v1/labels</code> endpoint.
	 * <p>
	 * GET requests send parameters in the query string. On Serverless and on
	 * Elasticsearch 9.5.0 and later, POST requests send the same parameters as an
	 * <code>application/x-www-form-urlencoded</code> body. Form-encoded POST
	 * requests are accepted only on authenticated TLS connections. If you send the
	 * same parameter in both the query string and the form body, the API returns
	 * <code>400</code> with the standard Elasticsearch error body.
	 * 
	 * @see <a href=
	 *      "https://www.elastic.co/docs/api/doc/elasticsearch/operation/operation-prometheus-labels">Documentation
	 *      on elastic.co</a>
	 */

	public LabelsResponse labels(LabelsRequest request) throws IOException, ElasticsearchException {
		@SuppressWarnings("unchecked")
		JsonEndpoint<LabelsRequest, LabelsResponse, ErrorResponse> endpoint = (JsonEndpoint<LabelsRequest, LabelsResponse, ErrorResponse>) LabelsRequest._ENDPOINT;

		return this.transport.performRequest(request, endpoint, this.transportOptions);
	}

	/**
	 * Get Prometheus label names.
	 * <p>
	 * Get the sorted names of the labels present on the matching time series. The
	 * endpoint mirrors the Prometheus <code>/api/v1/labels</code> endpoint.
	 * <p>
	 * GET requests send parameters in the query string. On Serverless and on
	 * Elasticsearch 9.5.0 and later, POST requests send the same parameters as an
	 * <code>application/x-www-form-urlencoded</code> body. Form-encoded POST
	 * requests are accepted only on authenticated TLS connections. If you send the
	 * same parameter in both the query string and the form body, the API returns
	 * <code>400</code> with the standard Elasticsearch error body.
	 * 
	 * @param fn
	 *            a function that initializes a builder to create the
	 *            {@link LabelsRequest}
	 * @see <a href=
	 *      "https://www.elastic.co/docs/api/doc/elasticsearch/operation/operation-prometheus-labels">Documentation
	 *      on elastic.co</a>
	 */

	public final LabelsResponse labels(Function<LabelsRequest.Builder, ObjectBuilder<LabelsRequest>> fn)
			throws IOException, ElasticsearchException {
		return labels(fn.apply(new LabelsRequest.Builder()).build());
	}

	/**
	 * Get Prometheus label names.
	 * <p>
	 * Get the sorted names of the labels present on the matching time series. The
	 * endpoint mirrors the Prometheus <code>/api/v1/labels</code> endpoint.
	 * <p>
	 * GET requests send parameters in the query string. On Serverless and on
	 * Elasticsearch 9.5.0 and later, POST requests send the same parameters as an
	 * <code>application/x-www-form-urlencoded</code> body. Form-encoded POST
	 * requests are accepted only on authenticated TLS connections. If you send the
	 * same parameter in both the query string and the form body, the API returns
	 * <code>400</code> with the standard Elasticsearch error body.
	 * 
	 * @see <a href=
	 *      "https://www.elastic.co/docs/api/doc/elasticsearch/operation/operation-prometheus-labels">Documentation
	 *      on elastic.co</a>
	 */

	public LabelsResponse labels() throws IOException, ElasticsearchException {
		return this.transport.performRequest(new LabelsRequest.Builder().build(), LabelsRequest._ENDPOINT,
				this.transportOptions);
	}

	// ----- Endpoint: prometheus.metadata

	/**
	 * Get Prometheus metric metadata.
	 * <p>
	 * Get the type and unit of the metrics in time series data streams, over a
	 * fixed 24-hour lookback. The <code>help</code> field is always an empty
	 * string. The endpoint mirrors the Prometheus <code>/api/v1/metadata</code>
	 * endpoint, without <code>match[]</code>, <code>start</code> and
	 * <code>end</code>.
	 * 
	 * @see <a href=
	 *      "https://www.elastic.co/docs/api/doc/elasticsearch/operation/operation-prometheus-metadata">Documentation
	 *      on elastic.co</a>
	 */

	public MetadataResponse metadata(MetadataRequest request) throws IOException, ElasticsearchException {
		@SuppressWarnings("unchecked")
		JsonEndpoint<MetadataRequest, MetadataResponse, ErrorResponse> endpoint = (JsonEndpoint<MetadataRequest, MetadataResponse, ErrorResponse>) MetadataRequest._ENDPOINT;

		return this.transport.performRequest(request, endpoint, this.transportOptions);
	}

	/**
	 * Get Prometheus metric metadata.
	 * <p>
	 * Get the type and unit of the metrics in time series data streams, over a
	 * fixed 24-hour lookback. The <code>help</code> field is always an empty
	 * string. The endpoint mirrors the Prometheus <code>/api/v1/metadata</code>
	 * endpoint, without <code>match[]</code>, <code>start</code> and
	 * <code>end</code>.
	 * 
	 * @param fn
	 *            a function that initializes a builder to create the
	 *            {@link MetadataRequest}
	 * @see <a href=
	 *      "https://www.elastic.co/docs/api/doc/elasticsearch/operation/operation-prometheus-metadata">Documentation
	 *      on elastic.co</a>
	 */

	public final MetadataResponse metadata(Function<MetadataRequest.Builder, ObjectBuilder<MetadataRequest>> fn)
			throws IOException, ElasticsearchException {
		return metadata(fn.apply(new MetadataRequest.Builder()).build());
	}

	/**
	 * Get Prometheus metric metadata.
	 * <p>
	 * Get the type and unit of the metrics in time series data streams, over a
	 * fixed 24-hour lookback. The <code>help</code> field is always an empty
	 * string. The endpoint mirrors the Prometheus <code>/api/v1/metadata</code>
	 * endpoint, without <code>match[]</code>, <code>start</code> and
	 * <code>end</code>.
	 * 
	 * @see <a href=
	 *      "https://www.elastic.co/docs/api/doc/elasticsearch/operation/operation-prometheus-metadata">Documentation
	 *      on elastic.co</a>
	 */

	public MetadataResponse metadata() throws IOException, ElasticsearchException {
		return this.transport.performRequest(new MetadataRequest.Builder().build(), MetadataRequest._ENDPOINT,
				this.transportOptions);
	}

	// ----- Endpoint: prometheus.query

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
	 * @see <a href=
	 *      "https://www.elastic.co/docs/api/doc/elasticsearch/operation/operation-prometheus-query">Documentation
	 *      on elastic.co</a>
	 */

	public QueryResponse query(QueryRequest request) throws IOException, ElasticsearchException {
		@SuppressWarnings("unchecked")
		JsonEndpoint<QueryRequest, QueryResponse, ErrorResponse> endpoint = (JsonEndpoint<QueryRequest, QueryResponse, ErrorResponse>) QueryRequest._ENDPOINT;

		return this.transport.performRequest(request, endpoint, this.transportOptions);
	}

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
	 * @param fn
	 *            a function that initializes a builder to create the
	 *            {@link QueryRequest}
	 * @see <a href=
	 *      "https://www.elastic.co/docs/api/doc/elasticsearch/operation/operation-prometheus-query">Documentation
	 *      on elastic.co</a>
	 */

	public final QueryResponse query(Function<QueryRequest.Builder, ObjectBuilder<QueryRequest>> fn)
			throws IOException, ElasticsearchException {
		return query(fn.apply(new QueryRequest.Builder()).build());
	}

	// ----- Endpoint: prometheus.query_exemplars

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
	 *      "https://www.elastic.co/docs/api/doc/elasticsearch#TODO">Documentation
	 *      on elastic.co</a>
	 */

	public QueryExemplarsResponse queryExemplars(QueryExemplarsRequest request)
			throws IOException, ElasticsearchException {
		@SuppressWarnings("unchecked")
		JsonEndpoint<QueryExemplarsRequest, QueryExemplarsResponse, ErrorResponse> endpoint = (JsonEndpoint<QueryExemplarsRequest, QueryExemplarsResponse, ErrorResponse>) QueryExemplarsRequest._ENDPOINT;

		return this.transport.performRequest(request, endpoint, this.transportOptions);
	}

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
	 * @param fn
	 *            a function that initializes a builder to create the
	 *            {@link QueryExemplarsRequest}
	 * @see <a href=
	 *      "https://www.elastic.co/docs/api/doc/elasticsearch#TODO">Documentation
	 *      on elastic.co</a>
	 */

	public final QueryExemplarsResponse queryExemplars(
			Function<QueryExemplarsRequest.Builder, ObjectBuilder<QueryExemplarsRequest>> fn)
			throws IOException, ElasticsearchException {
		return queryExemplars(fn.apply(new QueryExemplarsRequest.Builder()).build());
	}

	// ----- Endpoint: prometheus.query_range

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
	 * @see <a href=
	 *      "https://www.elastic.co/docs/api/doc/elasticsearch/operation/operation-prometheus-query-range">Documentation
	 *      on elastic.co</a>
	 */

	public QueryRangeResponse queryRange(QueryRangeRequest request) throws IOException, ElasticsearchException {
		@SuppressWarnings("unchecked")
		JsonEndpoint<QueryRangeRequest, QueryRangeResponse, ErrorResponse> endpoint = (JsonEndpoint<QueryRangeRequest, QueryRangeResponse, ErrorResponse>) QueryRangeRequest._ENDPOINT;

		return this.transport.performRequest(request, endpoint, this.transportOptions);
	}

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
	 * @param fn
	 *            a function that initializes a builder to create the
	 *            {@link QueryRangeRequest}
	 * @see <a href=
	 *      "https://www.elastic.co/docs/api/doc/elasticsearch/operation/operation-prometheus-query-range">Documentation
	 *      on elastic.co</a>
	 */

	public final QueryRangeResponse queryRange(Function<QueryRangeRequest.Builder, ObjectBuilder<QueryRangeRequest>> fn)
			throws IOException, ElasticsearchException {
		return queryRange(fn.apply(new QueryRangeRequest.Builder()).build());
	}

	// ----- Endpoint: prometheus.series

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
	 * @see <a href=
	 *      "https://www.elastic.co/docs/api/doc/elasticsearch/operation/operation-prometheus-series">Documentation
	 *      on elastic.co</a>
	 */

	public SeriesResponse series(SeriesRequest request) throws IOException, ElasticsearchException {
		@SuppressWarnings("unchecked")
		JsonEndpoint<SeriesRequest, SeriesResponse, ErrorResponse> endpoint = (JsonEndpoint<SeriesRequest, SeriesResponse, ErrorResponse>) SeriesRequest._ENDPOINT;

		return this.transport.performRequest(request, endpoint, this.transportOptions);
	}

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
	 * @param fn
	 *            a function that initializes a builder to create the
	 *            {@link SeriesRequest}
	 * @see <a href=
	 *      "https://www.elastic.co/docs/api/doc/elasticsearch/operation/operation-prometheus-series">Documentation
	 *      on elastic.co</a>
	 */

	public final SeriesResponse series(Function<SeriesRequest.Builder, ObjectBuilder<SeriesRequest>> fn)
			throws IOException, ElasticsearchException {
		return series(fn.apply(new SeriesRequest.Builder()).build());
	}

	// ----- Endpoint: prometheus.status_buildinfo

	/**
	 * Get Prometheus build information.
	 * <p>
	 * Get Elasticsearch build information in the format of the Prometheus
	 * <code>/api/v1/status/buildinfo</code> endpoint. Prometheus-compatible
	 * clients, such as Grafana, call this endpoint to identify the backend and the
	 * features it supports.
	 * 
	 * @see <a href=
	 *      "https://www.elastic.co/docs/api/doc/elasticsearch/operation/operation-prometheus-status-buildinfo">Documentation
	 *      on elastic.co</a>
	 */

	public StatusBuildinfoResponse statusBuildinfo(StatusBuildinfoRequest request)
			throws IOException, ElasticsearchException {
		@SuppressWarnings("unchecked")
		JsonEndpoint<StatusBuildinfoRequest, StatusBuildinfoResponse, ErrorResponse> endpoint = (JsonEndpoint<StatusBuildinfoRequest, StatusBuildinfoResponse, ErrorResponse>) StatusBuildinfoRequest._ENDPOINT;

		return this.transport.performRequest(request, endpoint, this.transportOptions);
	}

	/**
	 * Get Prometheus build information.
	 * <p>
	 * Get Elasticsearch build information in the format of the Prometheus
	 * <code>/api/v1/status/buildinfo</code> endpoint. Prometheus-compatible
	 * clients, such as Grafana, call this endpoint to identify the backend and the
	 * features it supports.
	 * 
	 * @param fn
	 *            a function that initializes a builder to create the
	 *            {@link StatusBuildinfoRequest}
	 * @see <a href=
	 *      "https://www.elastic.co/docs/api/doc/elasticsearch/operation/operation-prometheus-status-buildinfo">Documentation
	 *      on elastic.co</a>
	 */

	public final StatusBuildinfoResponse statusBuildinfo(
			Function<StatusBuildinfoRequest.Builder, ObjectBuilder<StatusBuildinfoRequest>> fn)
			throws IOException, ElasticsearchException {
		return statusBuildinfo(fn.apply(new StatusBuildinfoRequest.Builder()).build());
	}

	/**
	 * Get Prometheus build information.
	 * <p>
	 * Get Elasticsearch build information in the format of the Prometheus
	 * <code>/api/v1/status/buildinfo</code> endpoint. Prometheus-compatible
	 * clients, such as Grafana, call this endpoint to identify the backend and the
	 * features it supports.
	 * 
	 * @see <a href=
	 *      "https://www.elastic.co/docs/api/doc/elasticsearch/operation/operation-prometheus-status-buildinfo">Documentation
	 *      on elastic.co</a>
	 */

	public StatusBuildinfoResponse statusBuildinfo() throws IOException, ElasticsearchException {
		return this.transport.performRequest(new StatusBuildinfoRequest.Builder().build(),
				StatusBuildinfoRequest._ENDPOINT, this.transportOptions);
	}

}
