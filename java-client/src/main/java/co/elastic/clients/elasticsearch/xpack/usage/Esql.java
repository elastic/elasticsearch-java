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
import co.elastic.clients.json.ObjectBuilderDeserializer;
import co.elastic.clients.json.ObjectDeserializer;
import co.elastic.clients.util.ApiTypeHelper;
import co.elastic.clients.util.ObjectBuilder;
import jakarta.json.stream.JsonGenerator;
import java.lang.Long;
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

// typedef: xpack.usage.Esql

/**
 *
 * @see <a href="../../doc-files/api-spec.html#xpack.usage.Esql">API
 *      specification</a>
 */
@JsonpDeserializable
public class Esql extends Base {
	private final Map<String, Long> features;

	private final Map<String, EsqlQueries> queries;

	private final Map<String, Long> functions;

	private final Map<String, Long> settings;

	private final EsqlTook took;

	private final Map<String, Map<String, Long>> resolvedSettings;

	private final Map<String, Long> viewSettings;

	private final Map<String, Map<String, Long>> viewResolvedSettings;

	// ---------------------------------------------------------------------------------------------

	private Esql(Builder builder) {
		super(builder);

		this.features = ApiTypeHelper.unmodifiableRequired(builder.features, this, "features");
		this.queries = ApiTypeHelper.unmodifiableRequired(builder.queries, this, "queries");
		this.functions = ApiTypeHelper.unmodifiableRequired(builder.functions, this, "functions");
		this.settings = ApiTypeHelper.unmodifiableRequired(builder.settings, this, "settings");
		this.took = ApiTypeHelper.requireNonNull(builder.took, this, "took");
		this.resolvedSettings = ApiTypeHelper.unmodifiableRequired(builder.resolvedSettings, this, "resolvedSettings");
		this.viewSettings = ApiTypeHelper.unmodifiableRequired(builder.viewSettings, this, "viewSettings");
		this.viewResolvedSettings = ApiTypeHelper.unmodifiableRequired(builder.viewResolvedSettings, this,
				"viewResolvedSettings");

	}

	public static Esql of(Function<Builder, ObjectBuilder<Esql>> fn) {
		return fn.apply(new Builder()).build();
	}

	/**
	 * Required - Per-feature usage counters, keyed by ES|QL source command or
	 * language feature (for example <code>where</code>, <code>sort</code>,
	 * <code>stats</code>, <code>lookup_join</code>). Each value counts how many
	 * queries used that feature. Every known feature has an entry; unused features
	 * report 0.
	 * <p>
	 * API name: {@code features}
	 */
	public final Map<String, Long> features() {
		return this.features;
	}

	/**
	 * Required - Query counters keyed by client type, plus an <code>_all</code>
	 * entry that aggregates every client type. Currently all queries are recorded
	 * under <code>rest</code>, so <code>kibana</code> is always 0;
	 * <code>_all</code> holds the total.
	 * <p>
	 * API name: {@code queries}
	 */
	public final Map<String, EsqlQueries> queries() {
		return this.queries;
	}

	/**
	 * Required - Per-function usage counters, keyed by ES|QL function name (for
	 * example <code>max</code>, <code>coalesce</code>, <code>to_long</code>). Each
	 * value counts how many queries used that function. Every registered function
	 * has an entry; unused functions report 0.
	 * <p>
	 * API name: {@code functions}
	 */
	public final Map<String, Long> functions() {
		return this.functions;
	}

	/**
	 * Required - Per-setting usage counters, keyed by ES|QL query setting name (for
	 * example <code>time_zone</code>, <code>unmapped_fields</code>). Each value
	 * counts how many queries supplied that setting, either in the request body or
	 * with <code>SET</code> in the query. A setting supplied both ways is counted
	 * once.
	 * <p>
	 * API name: {@code settings}
	 */
	public final Map<String, Long> settings() {
		return this.settings;
	}

	/**
	 * Required - Histogram of query execution times. Each query is counted in
	 * exactly one bucket, the one its <code>took</code> time falls in.
	 * <p>
	 * API name: {@code took}
	 */
	public final EsqlTook took() {
		return this.took;
	}

	/**
	 * Required - Per-setting usage counters broken down by the setting's effective
	 * value in each query, whether the query supplied it or used the default. Keyed
	 * by ES|QL query setting name. Each value maps a value category to a count.
	 * <p>
	 * API name: {@code resolved_settings}
	 */
	public final Map<String, Map<String, Long>> resolvedSettings() {
		return this.resolvedSettings;
	}

	/**
	 * Required - Like <code>settings</code>, but counts the settings set inside the
	 * definitions of the views a query uses. Counted separately from the query's
	 * own settings.
	 * <p>
	 * API name: {@code view_settings}
	 */
	public final Map<String, Long> viewSettings() {
		return this.viewSettings;
	}

	/**
	 * Required - Like <code>resolved_settings</code>, but for the views a query
	 * uses: counts the effective value of each setting in the view definitions,
	 * whether a view set it or used the default. Counted separately from the
	 * query's own settings.
	 * <p>
	 * API name: {@code view_resolved_settings}
	 */
	public final Map<String, Map<String, Long>> viewResolvedSettings() {
		return this.viewResolvedSettings;
	}

	protected void serializeInternal(JsonGenerator generator, JsonpMapper mapper) {

		super.serializeInternal(generator, mapper);
		if (ApiTypeHelper.isDefined(this.features)) {
			generator.writeKey("features");
			generator.writeStartObject();
			for (Map.Entry<String, Long> item0 : this.features.entrySet()) {
				generator.writeKey(item0.getKey());
				generator.write(item0.getValue());

			}
			generator.writeEnd();

		}
		if (ApiTypeHelper.isDefined(this.queries)) {
			generator.writeKey("queries");
			generator.writeStartObject();
			for (Map.Entry<String, EsqlQueries> item0 : this.queries.entrySet()) {
				generator.writeKey(item0.getKey());
				item0.getValue().serialize(generator, mapper);

			}
			generator.writeEnd();

		}
		if (ApiTypeHelper.isDefined(this.functions)) {
			generator.writeKey("functions");
			generator.writeStartObject();
			for (Map.Entry<String, Long> item0 : this.functions.entrySet()) {
				generator.writeKey(item0.getKey());
				generator.write(item0.getValue());

			}
			generator.writeEnd();

		}
		if (ApiTypeHelper.isDefined(this.settings)) {
			generator.writeKey("settings");
			generator.writeStartObject();
			for (Map.Entry<String, Long> item0 : this.settings.entrySet()) {
				generator.writeKey(item0.getKey());
				generator.write(item0.getValue());

			}
			generator.writeEnd();

		}
		generator.writeKey("took");
		this.took.serialize(generator, mapper);

		if (ApiTypeHelper.isDefined(this.resolvedSettings)) {
			generator.writeKey("resolved_settings");
			generator.writeStartObject();
			for (Map.Entry<String, Map<String, Long>> item0 : this.resolvedSettings.entrySet()) {
				generator.writeKey(item0.getKey());
				generator.writeStartObject();
				if (item0.getValue() != null) {
					for (Map.Entry<String, Long> item1 : item0.getValue().entrySet()) {
						generator.writeKey(item1.getKey());
						generator.write(item1.getValue());

					}
				}
				generator.writeEnd();

			}
			generator.writeEnd();

		}
		if (ApiTypeHelper.isDefined(this.viewSettings)) {
			generator.writeKey("view_settings");
			generator.writeStartObject();
			for (Map.Entry<String, Long> item0 : this.viewSettings.entrySet()) {
				generator.writeKey(item0.getKey());
				generator.write(item0.getValue());

			}
			generator.writeEnd();

		}
		if (ApiTypeHelper.isDefined(this.viewResolvedSettings)) {
			generator.writeKey("view_resolved_settings");
			generator.writeStartObject();
			for (Map.Entry<String, Map<String, Long>> item0 : this.viewResolvedSettings.entrySet()) {
				generator.writeKey(item0.getKey());
				generator.writeStartObject();
				if (item0.getValue() != null) {
					for (Map.Entry<String, Long> item1 : item0.getValue().entrySet()) {
						generator.writeKey(item1.getKey());
						generator.write(item1.getValue());

					}
				}
				generator.writeEnd();

			}
			generator.writeEnd();

		}

	}

	// ---------------------------------------------------------------------------------------------

	/**
	 * Builder for {@link Esql}.
	 */

	public static class Builder extends Base.AbstractBuilder<Builder> implements ObjectBuilder<Esql> {
		private Map<String, Long> features;

		private Map<String, EsqlQueries> queries;

		private Map<String, Long> functions;

		private Map<String, Long> settings;

		private EsqlTook took;

		private Map<String, Map<String, Long>> resolvedSettings;

		private Map<String, Long> viewSettings;

		private Map<String, Map<String, Long>> viewResolvedSettings;

		public Builder() {
		}
		private Builder(Esql instance) {
			super(instance);
			this.features = instance.features;
			this.queries = instance.queries;
			this.functions = instance.functions;
			this.settings = instance.settings;
			this.took = instance.took;
			this.resolvedSettings = instance.resolvedSettings;
			this.viewSettings = instance.viewSettings;
			this.viewResolvedSettings = instance.viewResolvedSettings;

		}
		/**
		 * Required - Per-feature usage counters, keyed by ES|QL source command or
		 * language feature (for example <code>where</code>, <code>sort</code>,
		 * <code>stats</code>, <code>lookup_join</code>). Each value counts how many
		 * queries used that feature. Every known feature has an entry; unused features
		 * report 0.
		 * <p>
		 * API name: {@code features}
		 * <p>
		 * Adds all entries of <code>map</code> to <code>features</code>.
		 */
		public final Builder features(Map<String, Long> map) {
			this.features = _mapPutAll(this.features, map);
			return this;
		}

		/**
		 * Required - Per-feature usage counters, keyed by ES|QL source command or
		 * language feature (for example <code>where</code>, <code>sort</code>,
		 * <code>stats</code>, <code>lookup_join</code>). Each value counts how many
		 * queries used that feature. Every known feature has an entry; unused features
		 * report 0.
		 * <p>
		 * API name: {@code features}
		 * <p>
		 * Adds an entry to <code>features</code>.
		 */
		public final Builder features(String key, Long value) {
			this.features = _mapPut(this.features, key, value);
			return this;
		}

		/**
		 * Required - Query counters keyed by client type, plus an <code>_all</code>
		 * entry that aggregates every client type. Currently all queries are recorded
		 * under <code>rest</code>, so <code>kibana</code> is always 0;
		 * <code>_all</code> holds the total.
		 * <p>
		 * API name: {@code queries}
		 * <p>
		 * Adds all entries of <code>map</code> to <code>queries</code>.
		 */
		public final Builder queries(Map<String, EsqlQueries> map) {
			this.queries = _mapPutAll(this.queries, map);
			return this;
		}

		/**
		 * Required - Query counters keyed by client type, plus an <code>_all</code>
		 * entry that aggregates every client type. Currently all queries are recorded
		 * under <code>rest</code>, so <code>kibana</code> is always 0;
		 * <code>_all</code> holds the total.
		 * <p>
		 * API name: {@code queries}
		 * <p>
		 * Adds an entry to <code>queries</code>.
		 */
		public final Builder queries(String key, EsqlQueries value) {
			this.queries = _mapPut(this.queries, key, value);
			return this;
		}

		/**
		 * Required - Query counters keyed by client type, plus an <code>_all</code>
		 * entry that aggregates every client type. Currently all queries are recorded
		 * under <code>rest</code>, so <code>kibana</code> is always 0;
		 * <code>_all</code> holds the total.
		 * <p>
		 * API name: {@code queries}
		 * <p>
		 * Adds an entry to <code>queries</code> using a builder lambda.
		 */
		public final Builder queries(String key, Function<EsqlQueries.Builder, ObjectBuilder<EsqlQueries>> fn) {
			return queries(key, fn.apply(new EsqlQueries.Builder()).build());
		}

		/**
		 * Required - Per-function usage counters, keyed by ES|QL function name (for
		 * example <code>max</code>, <code>coalesce</code>, <code>to_long</code>). Each
		 * value counts how many queries used that function. Every registered function
		 * has an entry; unused functions report 0.
		 * <p>
		 * API name: {@code functions}
		 * <p>
		 * Adds all entries of <code>map</code> to <code>functions</code>.
		 */
		public final Builder functions(Map<String, Long> map) {
			this.functions = _mapPutAll(this.functions, map);
			return this;
		}

		/**
		 * Required - Per-function usage counters, keyed by ES|QL function name (for
		 * example <code>max</code>, <code>coalesce</code>, <code>to_long</code>). Each
		 * value counts how many queries used that function. Every registered function
		 * has an entry; unused functions report 0.
		 * <p>
		 * API name: {@code functions}
		 * <p>
		 * Adds an entry to <code>functions</code>.
		 */
		public final Builder functions(String key, Long value) {
			this.functions = _mapPut(this.functions, key, value);
			return this;
		}

		/**
		 * Required - Per-setting usage counters, keyed by ES|QL query setting name (for
		 * example <code>time_zone</code>, <code>unmapped_fields</code>). Each value
		 * counts how many queries supplied that setting, either in the request body or
		 * with <code>SET</code> in the query. A setting supplied both ways is counted
		 * once.
		 * <p>
		 * API name: {@code settings}
		 * <p>
		 * Adds all entries of <code>map</code> to <code>settings</code>.
		 */
		public final Builder settings(Map<String, Long> map) {
			this.settings = _mapPutAll(this.settings, map);
			return this;
		}

		/**
		 * Required - Per-setting usage counters, keyed by ES|QL query setting name (for
		 * example <code>time_zone</code>, <code>unmapped_fields</code>). Each value
		 * counts how many queries supplied that setting, either in the request body or
		 * with <code>SET</code> in the query. A setting supplied both ways is counted
		 * once.
		 * <p>
		 * API name: {@code settings}
		 * <p>
		 * Adds an entry to <code>settings</code>.
		 */
		public final Builder settings(String key, Long value) {
			this.settings = _mapPut(this.settings, key, value);
			return this;
		}

		/**
		 * Required - Histogram of query execution times. Each query is counted in
		 * exactly one bucket, the one its <code>took</code> time falls in.
		 * <p>
		 * API name: {@code took}
		 */
		public final Builder took(EsqlTook value) {
			this.took = value;
			return this;
		}

		/**
		 * Required - Histogram of query execution times. Each query is counted in
		 * exactly one bucket, the one its <code>took</code> time falls in.
		 * <p>
		 * API name: {@code took}
		 */
		public final Builder took(Function<EsqlTook.Builder, ObjectBuilder<EsqlTook>> fn) {
			return this.took(fn.apply(new EsqlTook.Builder()).build());
		}

		/**
		 * Required - Per-setting usage counters broken down by the setting's effective
		 * value in each query, whether the query supplied it or used the default. Keyed
		 * by ES|QL query setting name. Each value maps a value category to a count.
		 * <p>
		 * API name: {@code resolved_settings}
		 * <p>
		 * Adds all entries of <code>map</code> to <code>resolvedSettings</code>.
		 */
		public final Builder resolvedSettings(Map<String, Map<String, Long>> map) {
			this.resolvedSettings = _mapPutAll(this.resolvedSettings, map);
			return this;
		}

		/**
		 * Required - Per-setting usage counters broken down by the setting's effective
		 * value in each query, whether the query supplied it or used the default. Keyed
		 * by ES|QL query setting name. Each value maps a value category to a count.
		 * <p>
		 * API name: {@code resolved_settings}
		 * <p>
		 * Adds an entry to <code>resolvedSettings</code>.
		 */
		public final Builder resolvedSettings(String key, Map<String, Long> value) {
			this.resolvedSettings = _mapPut(this.resolvedSettings, key, value);
			return this;
		}

		/**
		 * Required - Like <code>settings</code>, but counts the settings set inside the
		 * definitions of the views a query uses. Counted separately from the query's
		 * own settings.
		 * <p>
		 * API name: {@code view_settings}
		 * <p>
		 * Adds all entries of <code>map</code> to <code>viewSettings</code>.
		 */
		public final Builder viewSettings(Map<String, Long> map) {
			this.viewSettings = _mapPutAll(this.viewSettings, map);
			return this;
		}

		/**
		 * Required - Like <code>settings</code>, but counts the settings set inside the
		 * definitions of the views a query uses. Counted separately from the query's
		 * own settings.
		 * <p>
		 * API name: {@code view_settings}
		 * <p>
		 * Adds an entry to <code>viewSettings</code>.
		 */
		public final Builder viewSettings(String key, Long value) {
			this.viewSettings = _mapPut(this.viewSettings, key, value);
			return this;
		}

		/**
		 * Required - Like <code>resolved_settings</code>, but for the views a query
		 * uses: counts the effective value of each setting in the view definitions,
		 * whether a view set it or used the default. Counted separately from the
		 * query's own settings.
		 * <p>
		 * API name: {@code view_resolved_settings}
		 * <p>
		 * Adds all entries of <code>map</code> to <code>viewResolvedSettings</code>.
		 */
		public final Builder viewResolvedSettings(Map<String, Map<String, Long>> map) {
			this.viewResolvedSettings = _mapPutAll(this.viewResolvedSettings, map);
			return this;
		}

		/**
		 * Required - Like <code>resolved_settings</code>, but for the views a query
		 * uses: counts the effective value of each setting in the view definitions,
		 * whether a view set it or used the default. Counted separately from the
		 * query's own settings.
		 * <p>
		 * API name: {@code view_resolved_settings}
		 * <p>
		 * Adds an entry to <code>viewResolvedSettings</code>.
		 */
		public final Builder viewResolvedSettings(String key, Map<String, Long> value) {
			this.viewResolvedSettings = _mapPut(this.viewResolvedSettings, key, value);
			return this;
		}

		@Override
		protected Builder self() {
			return this;
		}

		/**
		 * Builds a {@link Esql}.
		 *
		 * @throws NullPointerException
		 *             if some of the required fields are null.
		 */
		public Esql build() {
			_checkSingleUse();

			return new Esql(this);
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
	 * Json deserializer for {@link Esql}
	 */
	public static final JsonpDeserializer<Esql> _DESERIALIZER = ObjectBuilderDeserializer.lazy(Builder::new,
			Esql::setupEsqlDeserializer);

	protected static void setupEsqlDeserializer(ObjectDeserializer<Esql.Builder> op) {
		Base.setupBaseDeserializer(op);
		op.add(Builder::features, JsonpDeserializer.stringMapDeserializer(JsonpDeserializer.longDeserializer()),
				"features");
		op.add(Builder::queries, JsonpDeserializer.stringMapDeserializer(EsqlQueries._DESERIALIZER), "queries");
		op.add(Builder::functions, JsonpDeserializer.stringMapDeserializer(JsonpDeserializer.longDeserializer()),
				"functions");
		op.add(Builder::settings, JsonpDeserializer.stringMapDeserializer(JsonpDeserializer.longDeserializer()),
				"settings");
		op.add(Builder::took, EsqlTook._DESERIALIZER, "took");
		op.add(Builder::resolvedSettings,
				JsonpDeserializer.stringMapDeserializer(
						JsonpDeserializer.stringMapDeserializer(JsonpDeserializer.longDeserializer())),
				"resolved_settings");
		op.add(Builder::viewSettings, JsonpDeserializer.stringMapDeserializer(JsonpDeserializer.longDeserializer()),
				"view_settings");
		op.add(Builder::viewResolvedSettings,
				JsonpDeserializer.stringMapDeserializer(
						JsonpDeserializer.stringMapDeserializer(JsonpDeserializer.longDeserializer())),
				"view_resolved_settings");

	}

}
