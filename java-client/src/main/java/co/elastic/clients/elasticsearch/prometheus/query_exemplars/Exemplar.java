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

package co.elastic.clients.elasticsearch.prometheus.query_exemplars;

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
import java.lang.Double;
import java.lang.String;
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

// typedef: prometheus.query_exemplars.Exemplar

/**
 *
 * @see <a href=
 *      "../../doc-files/api-spec.html#prometheus.query_exemplars.Exemplar">API
 *      specification</a>
 */
@JsonpDeserializable
public class Exemplar implements JsonpSerializable {
	private final Map<String, String> labels;

	private final String value;

	private final double timestamp;

	// ---------------------------------------------------------------------------------------------

	private Exemplar(Builder builder) {

		this.labels = ApiTypeHelper.unmodifiableRequired(builder.labels, this, "labels");
		this.value = ApiTypeHelper.requireNonNull(builder.value, this, "value");
		this.timestamp = ApiTypeHelper.requireNonNull(builder.timestamp, this, "timestamp", 0);

	}

	public static Exemplar of(Function<Builder, ObjectBuilder<Exemplar>> fn) {
		return fn.apply(new Builder()).build();
	}

	/**
	 * Required - The labels of the exemplar, such as <code>trace_id</code>.
	 * <p>
	 * API name: {@code labels}
	 */
	public final Map<String, String> labels() {
		return this.labels;
	}

	/**
	 * Required - The exemplar value, as a string.
	 * <p>
	 * API name: {@code value}
	 */
	public final String value() {
		return this.value;
	}

	/**
	 * Required - The exemplar timestamp, in Unix seconds.
	 * <p>
	 * API name: {@code timestamp}
	 */
	public final double timestamp() {
		return this.timestamp;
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

		if (ApiTypeHelper.isDefined(this.labels)) {
			generator.writeKey("labels");
			generator.writeStartObject();
			for (Map.Entry<String, String> item0 : this.labels.entrySet()) {
				generator.writeKey(item0.getKey());
				generator.write(item0.getValue());

			}
			generator.writeEnd();

		}
		generator.writeKey("value");
		generator.write(this.value);

		generator.writeKey("timestamp");
		generator.write(this.timestamp);

	}

	@Override
	public String toString() {
		return JsonpUtils.toString(this);
	}

	// ---------------------------------------------------------------------------------------------

	/**
	 * Builder for {@link Exemplar}.
	 */

	public static class Builder extends WithJsonObjectBuilderBase<Builder> implements ObjectBuilder<Exemplar> {
		private Map<String, String> labels;

		private String value;

		private Double timestamp;

		public Builder() {
		}
		private Builder(Exemplar instance) {
			this.labels = instance.labels;
			this.value = instance.value;
			this.timestamp = instance.timestamp;

		}
		/**
		 * Required - The labels of the exemplar, such as <code>trace_id</code>.
		 * <p>
		 * API name: {@code labels}
		 * <p>
		 * Adds all entries of <code>map</code> to <code>labels</code>.
		 */
		public final Builder labels(Map<String, String> map) {
			this.labels = _mapPutAll(this.labels, map);
			return this;
		}

		/**
		 * Required - The labels of the exemplar, such as <code>trace_id</code>.
		 * <p>
		 * API name: {@code labels}
		 * <p>
		 * Adds an entry to <code>labels</code>.
		 */
		public final Builder labels(String key, String value) {
			this.labels = _mapPut(this.labels, key, value);
			return this;
		}

		/**
		 * Required - The exemplar value, as a string.
		 * <p>
		 * API name: {@code value}
		 */
		public final Builder value(String value) {
			this.value = value;
			return this;
		}

		/**
		 * Required - The exemplar timestamp, in Unix seconds.
		 * <p>
		 * API name: {@code timestamp}
		 */
		public final Builder timestamp(double value) {
			this.timestamp = value;
			return this;
		}

		@Override
		protected Builder self() {
			return this;
		}

		/**
		 * Builds a {@link Exemplar}.
		 *
		 * @throws NullPointerException
		 *             if some of the required fields are null.
		 */
		public Exemplar build() {
			_checkSingleUse();

			return new Exemplar(this);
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
	 * Json deserializer for {@link Exemplar}
	 */
	public static final JsonpDeserializer<Exemplar> _DESERIALIZER = ObjectBuilderDeserializer.lazy(Builder::new,
			Exemplar::setupExemplarDeserializer);

	protected static void setupExemplarDeserializer(ObjectDeserializer<Exemplar.Builder> op) {

		op.add(Builder::labels, JsonpDeserializer.stringMapDeserializer(JsonpDeserializer.stringDeserializer()),
				"labels");
		op.add(Builder::value, JsonpDeserializer.stringDeserializer(), "value");
		op.add(Builder::timestamp, JsonpDeserializer.doubleDeserializer(), "timestamp");

	}

}
