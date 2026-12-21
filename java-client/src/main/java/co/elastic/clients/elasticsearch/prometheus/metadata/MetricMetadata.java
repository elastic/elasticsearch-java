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

package co.elastic.clients.elasticsearch.prometheus.metadata;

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

// typedef: prometheus.metadata.MetricMetadata

/**
 *
 * @see <a href=
 *      "../../doc-files/api-spec.html#prometheus.metadata.MetricMetadata">API
 *      specification</a>
 */
@JsonpDeserializable
public class MetricMetadata implements JsonpSerializable {
	private final String type;

	private final String help;

	private final String unit;

	// ---------------------------------------------------------------------------------------------

	private MetricMetadata(Builder builder) {

		this.type = ApiTypeHelper.requireNonNull(builder.type, this, "type");
		this.help = ApiTypeHelper.requireNonNull(builder.help, this, "help");
		this.unit = ApiTypeHelper.requireNonNull(builder.unit, this, "unit");

	}

	public static MetricMetadata of(Function<Builder, ObjectBuilder<MetricMetadata>> fn) {
		return fn.apply(new Builder()).build();
	}

	/**
	 * Required - The metric type, such as <code>counter</code>, <code>gauge</code>
	 * or <code>histogram</code>.
	 * <p>
	 * API name: {@code type}
	 */
	public final String type() {
		return this.type;
	}

	/**
	 * Required - The help text. It is always an empty string.
	 * <p>
	 * API name: {@code help}
	 */
	public final String help() {
		return this.help;
	}

	/**
	 * Required - The metric unit, or an empty string if there is none.
	 * <p>
	 * API name: {@code unit}
	 */
	public final String unit() {
		return this.unit;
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

		generator.writeKey("type");
		generator.write(this.type);

		generator.writeKey("help");
		generator.write(this.help);

		generator.writeKey("unit");
		generator.write(this.unit);

	}

	@Override
	public String toString() {
		return JsonpUtils.toString(this);
	}

	// ---------------------------------------------------------------------------------------------

	/**
	 * Builder for {@link MetricMetadata}.
	 */

	public static class Builder extends WithJsonObjectBuilderBase<Builder> implements ObjectBuilder<MetricMetadata> {
		private String type;

		private String help;

		private String unit;

		public Builder() {
		}
		private Builder(MetricMetadata instance) {
			this.type = instance.type;
			this.help = instance.help;
			this.unit = instance.unit;

		}
		/**
		 * Required - The metric type, such as <code>counter</code>, <code>gauge</code>
		 * or <code>histogram</code>.
		 * <p>
		 * API name: {@code type}
		 */
		public final Builder type(String value) {
			this.type = value;
			return this;
		}

		/**
		 * Required - The help text. It is always an empty string.
		 * <p>
		 * API name: {@code help}
		 */
		public final Builder help(String value) {
			this.help = value;
			return this;
		}

		/**
		 * Required - The metric unit, or an empty string if there is none.
		 * <p>
		 * API name: {@code unit}
		 */
		public final Builder unit(String value) {
			this.unit = value;
			return this;
		}

		@Override
		protected Builder self() {
			return this;
		}

		/**
		 * Builds a {@link MetricMetadata}.
		 *
		 * @throws NullPointerException
		 *             if some of the required fields are null.
		 */
		public MetricMetadata build() {
			_checkSingleUse();

			return new MetricMetadata(this);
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
	 * Json deserializer for {@link MetricMetadata}
	 */
	public static final JsonpDeserializer<MetricMetadata> _DESERIALIZER = ObjectBuilderDeserializer.lazy(Builder::new,
			MetricMetadata::setupMetricMetadataDeserializer);

	protected static void setupMetricMetadataDeserializer(ObjectDeserializer<MetricMetadata.Builder> op) {

		op.add(Builder::type, JsonpDeserializer.stringDeserializer(), "type");
		op.add(Builder::help, JsonpDeserializer.stringDeserializer(), "help");
		op.add(Builder::unit, JsonpDeserializer.stringDeserializer(), "unit");

	}

}
