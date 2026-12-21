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

// typedef: prometheus.label_values.Response

/**
 *
 * @see <a href=
 *      "../doc-files/api-spec.html#prometheus.label_values.Response">API
 *      specification</a>
 */
@JsonpDeserializable
public class LabelValuesResponse implements JsonpSerializable {
	private final String status;

	private final List<String> data;

	private final List<String> warnings;

	// ---------------------------------------------------------------------------------------------

	private LabelValuesResponse(Builder builder) {

		this.status = ApiTypeHelper.requireNonNull(builder.status, this, "status");
		this.data = ApiTypeHelper.unmodifiableRequired(builder.data, this, "data");
		this.warnings = ApiTypeHelper.unmodifiable(builder.warnings);

	}

	public static LabelValuesResponse of(Function<Builder, ObjectBuilder<LabelValuesResponse>> fn) {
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
	 * Required - The sorted label values.
	 * <p>
	 * API name: {@code data}
	 */
	public final List<String> data() {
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

		if (ApiTypeHelper.isDefined(this.data)) {
			generator.writeKey("data");
			generator.writeStartArray();
			for (String item0 : this.data) {
				generator.write(item0);

			}
			generator.writeEnd();

		}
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
	 * Builder for {@link LabelValuesResponse}.
	 */

	public static class Builder extends WithJsonObjectBuilderBase<Builder>
			implements
				ObjectBuilder<LabelValuesResponse> {
		private String status;

		private List<String> data;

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
		 * Required - The sorted label values.
		 * <p>
		 * API name: {@code data}
		 * <p>
		 * Adds all elements of <code>list</code> to <code>data</code>.
		 */
		public final Builder data(List<String> list) {
			this.data = _listAddAll(this.data, list);
			return this;
		}

		/**
		 * Required - The sorted label values.
		 * <p>
		 * API name: {@code data}
		 * <p>
		 * Adds one or more values to <code>data</code>.
		 */
		public final Builder data(String value, String... values) {
			this.data = _listAdd(this.data, value, values);
			return this;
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
		 * Builds a {@link LabelValuesResponse}.
		 *
		 * @throws NullPointerException
		 *             if some of the required fields are null.
		 */
		public LabelValuesResponse build() {
			_checkSingleUse();

			return new LabelValuesResponse(this);
		}
	}

	// ---------------------------------------------------------------------------------------------

	/**
	 * Json deserializer for {@link LabelValuesResponse}
	 */
	public static final JsonpDeserializer<LabelValuesResponse> _DESERIALIZER = ObjectBuilderDeserializer
			.lazy(Builder::new, LabelValuesResponse::setupLabelValuesResponseDeserializer);

	protected static void setupLabelValuesResponseDeserializer(ObjectDeserializer<LabelValuesResponse.Builder> op) {

		op.add(Builder::status, JsonpDeserializer.stringDeserializer(), "status");
		op.add(Builder::data, JsonpDeserializer.arrayDeserializer(JsonpDeserializer.stringDeserializer()), "data");
		op.add(Builder::warnings, JsonpDeserializer.arrayDeserializer(JsonpDeserializer.stringDeserializer()),
				"warnings");

	}

}
