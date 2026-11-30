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

import co.elastic.clients.json.JsonpDeserializable;
import co.elastic.clients.json.JsonpDeserializer;
import co.elastic.clients.json.JsonpMapper;
import co.elastic.clients.json.JsonpSerializable;
import co.elastic.clients.json.JsonpUtils;
import co.elastic.clients.json.ObjectBuilderDeserializer;
import co.elastic.clients.json.ObjectDeserializer;
import co.elastic.clients.util.ApiTypeHelper;
import co.elastic.clients.util.ObjectBuilder;
import co.elastic.clients.util.WithJsonObjectBuilderBase;
import jakarta.json.stream.JsonGenerator;
import java.lang.String;
import java.util.List;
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

// typedef: prometheus.query_range.Response

/**
 *
 * @see <a href="../doc-files/api-spec.html#prometheus.query_range.Response">API
 *      specification</a>
 */
@JsonpDeserializable
public class QueryRangeResponse implements JsonpSerializable {
	private final String status;

	private final QueryResult data;

	private final List<String> warnings;

	// ---------------------------------------------------------------------------------------------

	private QueryRangeResponse(Builder builder) {

		this.status = ApiTypeHelper.requireNonNull(builder.status, this, "status");
		this.data = ApiTypeHelper.requireNonNull(builder.data, this, "data");
		this.warnings = ApiTypeHelper.unmodifiable(builder.warnings);

	}

	public static QueryRangeResponse of(Function<Builder, ObjectBuilder<QueryRangeResponse>> fn) {
		return fn.apply(new Builder()).build();
	}

	/**
	 * Required - The status of the request: <code>success</code>.
	 * <p>
	 * API name: {@code status}
	 */
	public final String status() {
		return this.status;
	}

	/**
	 * Required - API name: {@code data}
	 */
	public final QueryResult data() {
		return this.data;
	}

	/**
	 * Warnings, such as a notice that the results were truncated because of
	 * <code>limit</code>.
	 * <p>
	 * API name: {@code warnings}
	 */
	public final List<String> warnings() {
		return this.warnings;
	}

	/**
	 * Serialize this object to JSON.
	 */
	public void serialize(JsonGenerator generator, JsonpMapper mapper) {
		generator.writeStartObject();
		serializeInternal(generator, mapper);
		generator.writeEnd();
	}

	protected void serializeInternal(JsonGenerator generator, JsonpMapper mapper) {

		generator.writeKey("status");
		generator.write(this.status);

		generator.writeKey("data");
		this.data.serialize(generator, mapper);

		if (ApiTypeHelper.isDefined(this.warnings)) {
			generator.writeKey("warnings");
			generator.writeStartArray();
			for (String item0 : this.warnings) {
				generator.write(item0);

			}
			generator.writeEnd();

		}

	}

	@Override
	public String toString() {
		return JsonpUtils.toString(this);
	}

	// ---------------------------------------------------------------------------------------------

	/**
	 * Builder for {@link QueryRangeResponse}.
	 */

	public static class Builder extends WithJsonObjectBuilderBase<Builder>
			implements
				ObjectBuilder<QueryRangeResponse> {
		private String status;

		private QueryResult data;

		@Nullable
		private List<String> warnings;

		/**
		 * Required - The status of the request: <code>success</code>.
		 * <p>
		 * API name: {@code status}
		 */
		public final Builder status(String value) {
			this.status = value;
			return this;
		}

		/**
		 * Required - API name: {@code data}
		 */
		public final Builder data(QueryResult value) {
			this.data = value;
			return this;
		}

		/**
		 * Required - API name: {@code data}
		 */
		public final Builder data(Function<QueryResult.Builder, ObjectBuilder<QueryResult>> fn) {
			return this.data(fn.apply(new QueryResult.Builder()).build());
		}

		/**
		 * Warnings, such as a notice that the results were truncated because of
		 * <code>limit</code>.
		 * <p>
		 * API name: {@code warnings}
		 * <p>
		 * Adds all elements of <code>list</code> to <code>warnings</code>.
		 */
		public final Builder warnings(List<String> list) {
			this.warnings = _listAddAll(this.warnings, list);
			return this;
		}

		/**
		 * Warnings, such as a notice that the results were truncated because of
		 * <code>limit</code>.
		 * <p>
		 * API name: {@code warnings}
		 * <p>
		 * Adds one or more values to <code>warnings</code>.
		 */
		public final Builder warnings(String value, String... values) {
			this.warnings = _listAdd(this.warnings, value, values);
			return this;
		}

		@Override
		protected Builder self() {
			return this;
		}

		/**
		 * Builds a {@link QueryRangeResponse}.
		 *
		 * @throws NullPointerException
		 *             if some of the required fields are null.
		 */
		public QueryRangeResponse build() {
			_checkSingleUse();

			return new QueryRangeResponse(this);
		}
	}

	// ---------------------------------------------------------------------------------------------

	/**
	 * Json deserializer for {@link QueryRangeResponse}
	 */
	public static final JsonpDeserializer<QueryRangeResponse> _DESERIALIZER = ObjectBuilderDeserializer
			.lazy(Builder::new, QueryRangeResponse::setupQueryRangeResponseDeserializer);

	protected static void setupQueryRangeResponseDeserializer(ObjectDeserializer<QueryRangeResponse.Builder> op) {

		op.add(Builder::status, JsonpDeserializer.stringDeserializer(), "status");
		op.add(Builder::data, QueryResult._DESERIALIZER, "data");
		op.add(Builder::warnings, JsonpDeserializer.arrayDeserializer(JsonpDeserializer.stringDeserializer()),
				"warnings");

	}

}
