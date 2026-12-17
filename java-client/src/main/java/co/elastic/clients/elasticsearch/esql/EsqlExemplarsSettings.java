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

package co.elastic.clients.elasticsearch.esql;

import co.elastic.clients.json.JsonpDeserializable;
import co.elastic.clients.json.JsonpDeserializer;
import co.elastic.clients.json.JsonpMapper;
import co.elastic.clients.json.JsonpSerializable;
import co.elastic.clients.json.JsonpUtils;
import co.elastic.clients.json.ObjectBuilderDeserializer;
import co.elastic.clients.json.ObjectDeserializer;
import co.elastic.clients.util.ObjectBuilder;
import co.elastic.clients.util.WithJsonObjectBuilderBase;
import jakarta.json.stream.JsonGenerator;
import java.lang.Boolean;
import java.lang.Integer;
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

// typedef: esql._types.EsqlExemplarsSettings

/**
 *
 * @see <a href=
 *      "../doc-files/api-spec.html#esql._types.EsqlExemplarsSettings">API
 *      specification</a>
 */
@JsonpDeserializable
public class EsqlExemplarsSettings implements JsonpSerializable {
	@Nullable
	private final Integer limit;

	@Nullable
	private final Boolean includeTimeseries;

	// ---------------------------------------------------------------------------------------------

	private EsqlExemplarsSettings(Builder builder) {

		this.limit = builder.limit;
		this.includeTimeseries = builder.includeTimeseries;

	}

	public static EsqlExemplarsSettings of(Function<Builder, ObjectBuilder<EsqlExemplarsSettings>> fn) {
		return fn.apply(new Builder()).build();
	}

	/**
	 * The maximum number of exemplars to return. Without it, the default limit of a
	 * regular query applies.
	 * <p>
	 * API name: {@code limit}
	 */
	@Nullable
	public final Integer limit() {
		return this.limit;
	}

	/**
	 * When enabled, a <code>_timeseries</code> column is returned, holding the
	 * dimensions that identify the series each exemplar belongs to.
	 * <p>
	 * API name: {@code include_timeseries}
	 */
	@Nullable
	public final Boolean includeTimeseries() {
		return this.includeTimeseries;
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

		if (this.limit != null) {
			generator.writeKey("limit");
			generator.write(this.limit);

		}
		if (this.includeTimeseries != null) {
			generator.writeKey("include_timeseries");
			generator.write(this.includeTimeseries);

		}

	}

	@Override
	public String toString() {
		return JsonpUtils.toString(this);
	}

	// ---------------------------------------------------------------------------------------------

	/**
	 * Builder for {@link EsqlExemplarsSettings}.
	 */

	public static class Builder extends WithJsonObjectBuilderBase<Builder>
			implements
				ObjectBuilder<EsqlExemplarsSettings> {
		@Nullable
		private Integer limit;

		@Nullable
		private Boolean includeTimeseries;

		public Builder() {
		}
		private Builder(EsqlExemplarsSettings instance) {
			this.limit = instance.limit;
			this.includeTimeseries = instance.includeTimeseries;

		}
		/**
		 * The maximum number of exemplars to return. Without it, the default limit of a
		 * regular query applies.
		 * <p>
		 * API name: {@code limit}
		 */
		public final Builder limit(@Nullable Integer value) {
			this.limit = value;
			return this;
		}

		/**
		 * When enabled, a <code>_timeseries</code> column is returned, holding the
		 * dimensions that identify the series each exemplar belongs to.
		 * <p>
		 * API name: {@code include_timeseries}
		 */
		public final Builder includeTimeseries(@Nullable Boolean value) {
			this.includeTimeseries = value;
			return this;
		}

		@Override
		protected Builder self() {
			return this;
		}

		/**
		 * Builds a {@link EsqlExemplarsSettings}.
		 *
		 * @throws NullPointerException
		 *             if some of the required fields are null.
		 */
		public EsqlExemplarsSettings build() {
			_checkSingleUse();

			return new EsqlExemplarsSettings(this);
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
	 * Json deserializer for {@link EsqlExemplarsSettings}
	 */
	public static final JsonpDeserializer<EsqlExemplarsSettings> _DESERIALIZER = ObjectBuilderDeserializer
			.lazy(Builder::new, EsqlExemplarsSettings::setupEsqlExemplarsSettingsDeserializer);

	protected static void setupEsqlExemplarsSettingsDeserializer(ObjectDeserializer<EsqlExemplarsSettings.Builder> op) {

		op.add(Builder::limit, JsonpDeserializer.integerDeserializer(), "limit");
		op.add(Builder::includeTimeseries, JsonpDeserializer.booleanDeserializer(), "include_timeseries");

	}

}
