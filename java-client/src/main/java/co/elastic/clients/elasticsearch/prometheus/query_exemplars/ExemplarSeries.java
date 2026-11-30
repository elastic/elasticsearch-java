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
import java.lang.String;
import java.util.List;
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

// typedef: prometheus.query_exemplars.ExemplarSeries

/**
 *
 * @see <a href=
 *      "../../doc-files/api-spec.html#prometheus.query_exemplars.ExemplarSeries">API
 *      specification</a>
 */
@JsonpDeserializable
public class ExemplarSeries implements JsonpSerializable {
	private final Map<String, String> serieslabels;

	private final List<Exemplar> exemplars;

	// ---------------------------------------------------------------------------------------------

	private ExemplarSeries(Builder builder) {

		this.serieslabels = ApiTypeHelper.unmodifiableRequired(builder.serieslabels, this, "serieslabels");
		this.exemplars = ApiTypeHelper.unmodifiableRequired(builder.exemplars, this, "exemplars");

	}

	public static ExemplarSeries of(Function<Builder, ObjectBuilder<ExemplarSeries>> fn) {
		return fn.apply(new Builder()).build();
	}

	/**
	 * Required - The labels of the series that the exemplars belong to.
	 * <p>
	 * API name: {@code seriesLabels}
	 */
	public final Map<String, String> serieslabels() {
		return this.serieslabels;
	}

	/**
	 * Required - API name: {@code exemplars}
	 */
	public final List<Exemplar> exemplars() {
		return this.exemplars;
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

		if (ApiTypeHelper.isDefined(this.serieslabels)) {
			generator.writeKey("seriesLabels");
			generator.writeStartObject();
			for (Map.Entry<String, String> item0 : this.serieslabels.entrySet()) {
				generator.writeKey(item0.getKey());
				generator.write(item0.getValue());

			}
			generator.writeEnd();

		}
		if (ApiTypeHelper.isDefined(this.exemplars)) {
			generator.writeKey("exemplars");
			generator.writeStartArray();
			for (Exemplar item0 : this.exemplars) {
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
	 * Builder for {@link ExemplarSeries}.
	 */

	public static class Builder extends WithJsonObjectBuilderBase<Builder> implements ObjectBuilder<ExemplarSeries> {
		private Map<String, String> serieslabels;

		private List<Exemplar> exemplars;

		public Builder() {
		}
		private Builder(ExemplarSeries instance) {
			this.serieslabels = instance.serieslabels;
			this.exemplars = instance.exemplars;

		}
		/**
		 * Required - The labels of the series that the exemplars belong to.
		 * <p>
		 * API name: {@code seriesLabels}
		 * <p>
		 * Adds all entries of <code>map</code> to <code>serieslabels</code>.
		 */
		public final Builder serieslabels(Map<String, String> map) {
			this.serieslabels = _mapPutAll(this.serieslabels, map);
			return this;
		}

		/**
		 * Required - The labels of the series that the exemplars belong to.
		 * <p>
		 * API name: {@code seriesLabels}
		 * <p>
		 * Adds an entry to <code>serieslabels</code>.
		 */
		public final Builder serieslabels(String key, String value) {
			this.serieslabels = _mapPut(this.serieslabels, key, value);
			return this;
		}

		/**
		 * Required - API name: {@code exemplars}
		 * <p>
		 * Adds all elements of <code>list</code> to <code>exemplars</code>.
		 */
		public final Builder exemplars(List<Exemplar> list) {
			this.exemplars = _listAddAll(this.exemplars, list);
			return this;
		}

		/**
		 * Required - API name: {@code exemplars}
		 * <p>
		 * Adds one or more values to <code>exemplars</code>.
		 */
		public final Builder exemplars(Exemplar value, Exemplar... values) {
			this.exemplars = _listAdd(this.exemplars, value, values);
			return this;
		}

		/**
		 * Required - API name: {@code exemplars}
		 * <p>
		 * Adds a value to <code>exemplars</code> using a builder lambda.
		 */
		public final Builder exemplars(Function<Exemplar.Builder, ObjectBuilder<Exemplar>> fn) {
			return exemplars(fn.apply(new Exemplar.Builder()).build());
		}

		@Override
		protected Builder self() {
			return this;
		}

		/**
		 * Builds a {@link ExemplarSeries}.
		 *
		 * @throws NullPointerException
		 *             if some of the required fields are null.
		 */
		public ExemplarSeries build() {
			_checkSingleUse();

			return new ExemplarSeries(this);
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
	 * Json deserializer for {@link ExemplarSeries}
	 */
	public static final JsonpDeserializer<ExemplarSeries> _DESERIALIZER = ObjectBuilderDeserializer.lazy(Builder::new,
			ExemplarSeries::setupExemplarSeriesDeserializer);

	protected static void setupExemplarSeriesDeserializer(ObjectDeserializer<ExemplarSeries.Builder> op) {

		op.add(Builder::serieslabels, JsonpDeserializer.stringMapDeserializer(JsonpDeserializer.stringDeserializer()),
				"seriesLabels");
		op.add(Builder::exemplars, JsonpDeserializer.arrayDeserializer(Exemplar._DESERIALIZER), "exemplars");

	}

}
