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
import co.elastic.clients.json.ObjectDeserializer;
import co.elastic.clients.json.UnionDeserializer;
import co.elastic.clients.util.ApiTypeHelper;
import co.elastic.clients.util.ObjectBuilder;
import co.elastic.clients.util.ObjectBuilderBase;
import co.elastic.clients.util.TaggedUnion;
import co.elastic.clients.util.TaggedUnionUtils;
import jakarta.json.stream.JsonGenerator;
import java.lang.Boolean;
import java.lang.Object;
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

// typedef: esql._types.EsqlExemplars

/**
 * The <code>exemplars</code> query setting. It can be a boolean that toggles
 * exemplars with default settings, or a map that enables them with custom
 * settings.
 * 
 * @see <a href="../doc-files/api-spec.html#esql._types.EsqlExemplars">API
 *      specification</a>
 */
@JsonpDeserializable
public class EsqlExemplars implements TaggedUnion<EsqlExemplars.Kind, Object>, JsonpSerializable {

	public enum Kind {
		Settings, Enabled

	}

	private final Kind _kind;
	private final Object _value;

	@Override
	public final Kind _kind() {
		return _kind;
	}

	@Override
	public final Object _get() {
		return _value;
	}

	private EsqlExemplars(Kind kind, Object value) {
		this._kind = kind;
		this._value = value;
	}

	private EsqlExemplars(Builder builder) {

		this._kind = ApiTypeHelper.requireNonNull(builder._kind, builder, "<variant kind>");
		this._value = ApiTypeHelper.requireNonNull(builder._value, builder, "<variant value>");

	}

	public static EsqlExemplars of(Function<Builder, ObjectBuilder<EsqlExemplars>> fn) {
		return fn.apply(new Builder()).build();
	}

	/**
	 * Is this variant instance of kind {@code settings}?
	 */
	public boolean isSettings() {
		return _kind == Kind.Settings;
	}

	/**
	 * Get the {@code settings} variant value.
	 *
	 * @throws IllegalStateException
	 *             if the current variant is not of the {@code settings} kind.
	 */
	public EsqlExemplarsSettings settings() {
		return TaggedUnionUtils.get(this, Kind.Settings);
	}

	/**
	 * Is this variant instance of kind {@code enabled}?
	 */
	public boolean isEnabled() {
		return _kind == Kind.Enabled;
	}

	/**
	 * Get the {@code enabled} variant value.
	 *
	 * @throws IllegalStateException
	 *             if the current variant is not of the {@code enabled} kind.
	 */
	public Boolean enabled() {
		return TaggedUnionUtils.get(this, Kind.Enabled);
	}

	@Override
	public void serialize(JsonGenerator generator, JsonpMapper mapper) {
		if (_value instanceof JsonpSerializable) {
			((JsonpSerializable) _value).serialize(generator, mapper);
		} else {
			switch (_kind) {
				case Enabled :
					generator.write(((Boolean) this._value));

					break;
			}
		}

	}

	@Override
	public String toString() {
		return JsonpUtils.toString(this);
	}

	public static class Builder extends ObjectBuilderBase implements ObjectBuilder<EsqlExemplars> {
		private Kind _kind;
		private Object _value;

		public ObjectBuilder<EsqlExemplars> settings(EsqlExemplarsSettings v) {
			this._kind = Kind.Settings;
			this._value = v;
			return this;
		}

		public ObjectBuilder<EsqlExemplars> settings(
				Function<EsqlExemplarsSettings.Builder, ObjectBuilder<EsqlExemplarsSettings>> fn) {
			return this.settings(fn.apply(new EsqlExemplarsSettings.Builder()).build());
		}

		public ObjectBuilder<EsqlExemplars> enabled(Boolean v) {
			this._kind = Kind.Enabled;
			this._value = v;
			return this;
		}

		public EsqlExemplars build() {
			_checkSingleUse();
			return new EsqlExemplars(this);
		}

	}

	private static JsonpDeserializer<EsqlExemplars> buildEsqlExemplarsDeserializer() {
		return new UnionDeserializer.Builder<EsqlExemplars, Kind, Object>(EsqlExemplars::new, false)
				.addMember(Kind.Settings, EsqlExemplarsSettings._DESERIALIZER)
				.addMember(Kind.Enabled, JsonpDeserializer.booleanDeserializer()).build();
	}

	public static final JsonpDeserializer<EsqlExemplars> _DESERIALIZER = JsonpDeserializer
			.lazy(EsqlExemplars::buildEsqlExemplarsDeserializer);
}
