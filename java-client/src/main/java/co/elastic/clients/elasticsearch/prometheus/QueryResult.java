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

import co.elastic.clients.json.JsonData;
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

// typedef: prometheus._types.QueryResult

/**
 *
 * @see <a href="../doc-files/api-spec.html#prometheus._types.QueryResult">API
 *      specification</a>
 */
@JsonpDeserializable
public class QueryResult implements JsonpSerializable {
	private final String resulttype;

	private final List<JsonData> result;

	// ---------------------------------------------------------------------------------------------

	private QueryResult(Builder builder) {

		this.resulttype = ApiTypeHelper.requireNonNull(builder.resulttype, this, "resulttype");
		this.result = ApiTypeHelper.unmodifiableRequired(builder.result, this, "result");

	}

	public static QueryResult of(Function<Builder, ObjectBuilder<QueryResult>> fn) {
		return fn.apply(new Builder()).build();
	}

	/**
	 * Required - The type of the result: <code>vector</code> for an instant query,
	 * <code>matrix</code> for a range query.
	 * <p>
	 * API name: {@code resultType}
	 */
	public final String resulttype() {
		return this.resulttype;
	}

	/**
	 * Required - The result series. Sample values are JSON strings, including
	 * <code>NaN</code>, <code>+Inf</code> and <code>-Inf</code>.
	 * <p>
	 * API name: {@code result}
	 */
	public final List<JsonData> result() {
		return this.result;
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

		generator.writeKey("resultType");
		generator.write(this.resulttype);

		if (ApiTypeHelper.isDefined(this.result)) {
			generator.writeKey("result");
			generator.writeStartArray();
			for (JsonData item0 : this.result) {
				item0.serialize(generator, mapper);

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
	 * Builder for {@link QueryResult}.
	 */

	public static class Builder extends WithJsonObjectBuilderBase<Builder> implements ObjectBuilder<QueryResult> {
		private String resulttype;

		private List<JsonData> result;

		public Builder() {
		}
		private Builder(QueryResult instance) {
			this.resulttype = instance.resulttype;
			this.result = instance.result;

		}
		/**
		 * Required - The type of the result: <code>vector</code> for an instant query,
		 * <code>matrix</code> for a range query.
		 * <p>
		 * API name: {@code resultType}
		 */
		public final Builder resulttype(String value) {
			this.resulttype = value;
			return this;
		}

		/**
		 * Required - The result series. Sample values are JSON strings, including
		 * <code>NaN</code>, <code>+Inf</code> and <code>-Inf</code>.
		 * <p>
		 * API name: {@code result}
		 * <p>
		 * Adds all elements of <code>list</code> to <code>result</code>.
		 */
		public final Builder result(List<JsonData> list) {
			this.result = _listAddAll(this.result, list);
			return this;
		}

		/**
		 * Required - The result series. Sample values are JSON strings, including
		 * <code>NaN</code>, <code>+Inf</code> and <code>-Inf</code>.
		 * <p>
		 * API name: {@code result}
		 * <p>
		 * Adds one or more values to <code>result</code>.
		 */
		public final Builder result(JsonData value, JsonData... values) {
			this.result = _listAdd(this.result, value, values);
			return this;
		}

		@Override
		protected Builder self() {
			return this;
		}

		/**
		 * Builds a {@link QueryResult}.
		 *
		 * @throws NullPointerException
		 *             if some of the required fields are null.
		 */
		public QueryResult build() {
			_checkSingleUse();

			return new QueryResult(this);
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
	 * Json deserializer for {@link QueryResult}
	 */
	public static final JsonpDeserializer<QueryResult> _DESERIALIZER = ObjectBuilderDeserializer.lazy(Builder::new,
			QueryResult::setupQueryResultDeserializer);

	protected static void setupQueryResultDeserializer(ObjectDeserializer<QueryResult.Builder> op) {

		op.add(Builder::resulttype, JsonpDeserializer.stringDeserializer(), "resultType");
		op.add(Builder::result, JsonpDeserializer.arrayDeserializer(JsonData._DESERIALIZER), "result");

	}

}
