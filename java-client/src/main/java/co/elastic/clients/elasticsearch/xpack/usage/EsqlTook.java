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

package co.elastic.clients.elasticsearch.xpack.usage;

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
import java.lang.Long;
import java.util.Objects;
import java.util.function.Function;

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

// typedef: xpack.usage.EsqlTook

/**
 *
 * @see <a href="../../doc-files/api-spec.html#xpack.usage.EsqlTook">API
 *      specification</a>
 */
@JsonpDeserializable
public class EsqlTook implements JsonpSerializable {
	private final long lt10ms;

	private final long lt100ms;

	private final long lt1s;

	private final long lt10s;

	private final long lt1m;

	private final long lt10m;

	private final long lt1h;

	private final long lt10h;

	private final long lt1d;

	private final long gt1d;

	// ---------------------------------------------------------------------------------------------

	private EsqlTook(Builder builder) {

		this.lt10ms = ApiTypeHelper.requireNonNull(builder.lt10ms, this, "lt10ms", 0);
		this.lt100ms = ApiTypeHelper.requireNonNull(builder.lt100ms, this, "lt100ms", 0);
		this.lt1s = ApiTypeHelper.requireNonNull(builder.lt1s, this, "lt1s", 0);
		this.lt10s = ApiTypeHelper.requireNonNull(builder.lt10s, this, "lt10s", 0);
		this.lt1m = ApiTypeHelper.requireNonNull(builder.lt1m, this, "lt1m", 0);
		this.lt10m = ApiTypeHelper.requireNonNull(builder.lt10m, this, "lt10m", 0);
		this.lt1h = ApiTypeHelper.requireNonNull(builder.lt1h, this, "lt1h", 0);
		this.lt10h = ApiTypeHelper.requireNonNull(builder.lt10h, this, "lt10h", 0);
		this.lt1d = ApiTypeHelper.requireNonNull(builder.lt1d, this, "lt1d", 0);
		this.gt1d = ApiTypeHelper.requireNonNull(builder.gt1d, this, "gt1d", 0);

	}

	public static EsqlTook of(Function<Builder, ObjectBuilder<EsqlTook>> fn) {
		return fn.apply(new Builder()).build();
	}

	/**
	 * Required - Queries that took less than 10 milliseconds.
	 * <p>
	 * API name: {@code lt_10ms}
	 */
	public final long lt10ms() {
		return this.lt10ms;
	}

	/**
	 * Required - Queries that took at least 10 milliseconds and less than 100
	 * milliseconds.
	 * <p>
	 * API name: {@code lt_100ms}
	 */
	public final long lt100ms() {
		return this.lt100ms;
	}

	/**
	 * Required - Queries that took at least 100 milliseconds and less than 1
	 * second.
	 * <p>
	 * API name: {@code lt_1s}
	 */
	public final long lt1s() {
		return this.lt1s;
	}

	/**
	 * Required - Queries that took at least 1 second and less than 10 seconds.
	 * <p>
	 * API name: {@code lt_10s}
	 */
	public final long lt10s() {
		return this.lt10s;
	}

	/**
	 * Required - Queries that took at least 10 seconds and less than 1 minute.
	 * <p>
	 * API name: {@code lt_1m}
	 */
	public final long lt1m() {
		return this.lt1m;
	}

	/**
	 * Required - Queries that took at least 1 minute and less than 10 minutes.
	 * <p>
	 * API name: {@code lt_10m}
	 */
	public final long lt10m() {
		return this.lt10m;
	}

	/**
	 * Required - Queries that took at least 10 minutes and less than 1 hour.
	 * <p>
	 * API name: {@code lt_1h}
	 */
	public final long lt1h() {
		return this.lt1h;
	}

	/**
	 * Required - Queries that took at least 1 hour and less than 10 hours.
	 * <p>
	 * API name: {@code lt_10h}
	 */
	public final long lt10h() {
		return this.lt10h;
	}

	/**
	 * Required - Queries that took at least 10 hours and less than 1 day.
	 * <p>
	 * API name: {@code lt_1d}
	 */
	public final long lt1d() {
		return this.lt1d;
	}

	/**
	 * Required - Queries that took 1 day or more.
	 * <p>
	 * API name: {@code gt_1d}
	 */
	public final long gt1d() {
		return this.gt1d;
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

		generator.writeKey("lt_10ms");
		generator.write(this.lt10ms);

		generator.writeKey("lt_100ms");
		generator.write(this.lt100ms);

		generator.writeKey("lt_1s");
		generator.write(this.lt1s);

		generator.writeKey("lt_10s");
		generator.write(this.lt10s);

		generator.writeKey("lt_1m");
		generator.write(this.lt1m);

		generator.writeKey("lt_10m");
		generator.write(this.lt10m);

		generator.writeKey("lt_1h");
		generator.write(this.lt1h);

		generator.writeKey("lt_10h");
		generator.write(this.lt10h);

		generator.writeKey("lt_1d");
		generator.write(this.lt1d);

		generator.writeKey("gt_1d");
		generator.write(this.gt1d);

	}

	@Override
	public String toString() {
		return JsonpUtils.toString(this);
	}

	// ---------------------------------------------------------------------------------------------

	/**
	 * Builder for {@link EsqlTook}.
	 */

	public static class Builder extends WithJsonObjectBuilderBase<Builder> implements ObjectBuilder<EsqlTook> {
		private Long lt10ms;

		private Long lt100ms;

		private Long lt1s;

		private Long lt10s;

		private Long lt1m;

		private Long lt10m;

		private Long lt1h;

		private Long lt10h;

		private Long lt1d;

		private Long gt1d;

		public Builder() {
		}
		private Builder(EsqlTook instance) {
			this.lt10ms = instance.lt10ms;
			this.lt100ms = instance.lt100ms;
			this.lt1s = instance.lt1s;
			this.lt10s = instance.lt10s;
			this.lt1m = instance.lt1m;
			this.lt10m = instance.lt10m;
			this.lt1h = instance.lt1h;
			this.lt10h = instance.lt10h;
			this.lt1d = instance.lt1d;
			this.gt1d = instance.gt1d;

		}
		/**
		 * Required - Queries that took less than 10 milliseconds.
		 * <p>
		 * API name: {@code lt_10ms}
		 */
		public final Builder lt10ms(long value) {
			this.lt10ms = value;
			return this;
		}

		/**
		 * Required - Queries that took at least 10 milliseconds and less than 100
		 * milliseconds.
		 * <p>
		 * API name: {@code lt_100ms}
		 */
		public final Builder lt100ms(long value) {
			this.lt100ms = value;
			return this;
		}

		/**
		 * Required - Queries that took at least 100 milliseconds and less than 1
		 * second.
		 * <p>
		 * API name: {@code lt_1s}
		 */
		public final Builder lt1s(long value) {
			this.lt1s = value;
			return this;
		}

		/**
		 * Required - Queries that took at least 1 second and less than 10 seconds.
		 * <p>
		 * API name: {@code lt_10s}
		 */
		public final Builder lt10s(long value) {
			this.lt10s = value;
			return this;
		}

		/**
		 * Required - Queries that took at least 10 seconds and less than 1 minute.
		 * <p>
		 * API name: {@code lt_1m}
		 */
		public final Builder lt1m(long value) {
			this.lt1m = value;
			return this;
		}

		/**
		 * Required - Queries that took at least 1 minute and less than 10 minutes.
		 * <p>
		 * API name: {@code lt_10m}
		 */
		public final Builder lt10m(long value) {
			this.lt10m = value;
			return this;
		}

		/**
		 * Required - Queries that took at least 10 minutes and less than 1 hour.
		 * <p>
		 * API name: {@code lt_1h}
		 */
		public final Builder lt1h(long value) {
			this.lt1h = value;
			return this;
		}

		/**
		 * Required - Queries that took at least 1 hour and less than 10 hours.
		 * <p>
		 * API name: {@code lt_10h}
		 */
		public final Builder lt10h(long value) {
			this.lt10h = value;
			return this;
		}

		/**
		 * Required - Queries that took at least 10 hours and less than 1 day.
		 * <p>
		 * API name: {@code lt_1d}
		 */
		public final Builder lt1d(long value) {
			this.lt1d = value;
			return this;
		}

		/**
		 * Required - Queries that took 1 day or more.
		 * <p>
		 * API name: {@code gt_1d}
		 */
		public final Builder gt1d(long value) {
			this.gt1d = value;
			return this;
		}

		@Override
		protected Builder self() {
			return this;
		}

		/**
		 * Builds a {@link EsqlTook}.
		 *
		 * @throws NullPointerException
		 *             if some of the required fields are null.
		 */
		public EsqlTook build() {
			_checkSingleUse();

			return new EsqlTook(this);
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
	 * Json deserializer for {@link EsqlTook}
	 */
	public static final JsonpDeserializer<EsqlTook> _DESERIALIZER = ObjectBuilderDeserializer.lazy(Builder::new,
			EsqlTook::setupEsqlTookDeserializer);

	protected static void setupEsqlTookDeserializer(ObjectDeserializer<EsqlTook.Builder> op) {

		op.add(Builder::lt10ms, JsonpDeserializer.longDeserializer(), "lt_10ms");
		op.add(Builder::lt100ms, JsonpDeserializer.longDeserializer(), "lt_100ms");
		op.add(Builder::lt1s, JsonpDeserializer.longDeserializer(), "lt_1s");
		op.add(Builder::lt10s, JsonpDeserializer.longDeserializer(), "lt_10s");
		op.add(Builder::lt1m, JsonpDeserializer.longDeserializer(), "lt_1m");
		op.add(Builder::lt10m, JsonpDeserializer.longDeserializer(), "lt_10m");
		op.add(Builder::lt1h, JsonpDeserializer.longDeserializer(), "lt_1h");
		op.add(Builder::lt10h, JsonpDeserializer.longDeserializer(), "lt_10h");
		op.add(Builder::lt1d, JsonpDeserializer.longDeserializer(), "lt_1d");
		op.add(Builder::gt1d, JsonpDeserializer.longDeserializer(), "gt_1d");

	}

}
