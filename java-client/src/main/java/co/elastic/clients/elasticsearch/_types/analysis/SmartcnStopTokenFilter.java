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

package co.elastic.clients.elasticsearch._types.analysis;

import co.elastic.clients.json.JsonpDeserializable;
import co.elastic.clients.json.JsonpDeserializer;
import co.elastic.clients.json.JsonpMapper;
import co.elastic.clients.json.ObjectBuilderDeserializer;
import co.elastic.clients.json.ObjectDeserializer;
import co.elastic.clients.util.ApiTypeHelper;
import co.elastic.clients.util.ObjectBuilder;
import jakarta.json.stream.JsonGenerator;
import java.lang.Boolean;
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

// typedef: _types.analysis.SmartcnStopTokenFilter

/**
 * Removes the stop words that the <code>smartcn</code> analyzer uses, along
 * with any custom stop words, provided by the <code>analysis-smartcn</code>
 * plugin.
 * 
 * @see <a href=
 *      "../../doc-files/api-spec.html#_types.analysis.SmartcnStopTokenFilter">API
 *      specification</a>
 */
@JsonpDeserializable
public class SmartcnStopTokenFilter extends TokenFilterBase implements TokenFilterDefinitionVariant {
	private final List<String> stopwords;

	@Nullable
	private final String stopwordsPath;

	@Nullable
	private final Boolean ignoreCase;

	@Nullable
	private final Boolean removeTrailing;

	// ---------------------------------------------------------------------------------------------

	private SmartcnStopTokenFilter(Builder builder) {
		super(builder);

		this.stopwords = ApiTypeHelper.unmodifiable(builder.stopwords);
		this.stopwordsPath = builder.stopwordsPath;
		this.ignoreCase = builder.ignoreCase;
		this.removeTrailing = builder.removeTrailing;

	}

	public static SmartcnStopTokenFilter of(Function<Builder, ObjectBuilder<SmartcnStopTokenFilter>> fn) {
		return fn.apply(new Builder()).build();
	}

	/**
	 * TokenFilterDefinition variant kind.
	 */
	@Override
	public TokenFilterDefinition.Kind _tokenFilterDefinitionKind() {
		return TokenFilterDefinition.Kind.SmartcnStop;
	}

	/**
	 * The stop words to remove. This filter supports only the
	 * <code>_smartcn_</code> predefined list. Use <code>_none_</code> for no stop
	 * words, or an array of stop words that can include <code>_smartcn_</code> to
	 * add the predefined list to custom stop words. Defaults to
	 * <code>_smartcn_</code>.
	 * <p>
	 * API name: {@code stopwords}
	 */
	public final List<String> stopwords() {
		return this.stopwords;
	}

	/**
	 * The path to a file that contains a list of stop words to remove. This path
	 * must be absolute or relative to the <code>config</code> location, and the
	 * file must be UTF-8 encoded. Each stop word in the file must be separated by a
	 * line break.
	 * <p>
	 * API name: {@code stopwords_path}
	 */
	@Nullable
	public final String stopwordsPath() {
		return this.stopwordsPath;
	}

	/**
	 * If <code>true</code>, stop word matching is case insensitive.
	 * <p>
	 * API name: {@code ignore_case}
	 */
	@Nullable
	public final Boolean ignoreCase() {
		return this.ignoreCase;
	}

	/**
	 * If <code>true</code>, the last token of a stream is removed if it's a stop
	 * word.
	 * <p>
	 * API name: {@code remove_trailing}
	 */
	@Nullable
	public final Boolean removeTrailing() {
		return this.removeTrailing;
	}

	protected void serializeInternal(JsonGenerator generator, JsonpMapper mapper) {

		generator.write("type", "smartcn_stop");
		super.serializeInternal(generator, mapper);
		if (ApiTypeHelper.isDefined(this.stopwords)) {
			generator.writeKey("stopwords");
			generator.writeStartArray();
			for (String item0 : this.stopwords) {
				generator.write(item0);

			}
			generator.writeEnd();

		}
		if (this.stopwordsPath != null) {
			generator.writeKey("stopwords_path");
			generator.write(this.stopwordsPath);

		}
		if (this.ignoreCase != null) {
			generator.writeKey("ignore_case");
			generator.write(this.ignoreCase);

		}
		if (this.removeTrailing != null) {
			generator.writeKey("remove_trailing");
			generator.write(this.removeTrailing);

		}

	}

	// ---------------------------------------------------------------------------------------------

	/**
	 * Builder for {@link SmartcnStopTokenFilter}.
	 */

	public static class Builder extends TokenFilterBase.AbstractBuilder<Builder>
			implements
				ObjectBuilder<SmartcnStopTokenFilter> {
		@Nullable
		private List<String> stopwords;

		@Nullable
		private String stopwordsPath;

		@Nullable
		private Boolean ignoreCase;

		@Nullable
		private Boolean removeTrailing;

		public Builder() {
		}
		private Builder(SmartcnStopTokenFilter instance) {
			super(instance);
			this.stopwords = instance.stopwords;
			this.stopwordsPath = instance.stopwordsPath;
			this.ignoreCase = instance.ignoreCase;
			this.removeTrailing = instance.removeTrailing;

		}
		/**
		 * The stop words to remove. This filter supports only the
		 * <code>_smartcn_</code> predefined list. Use <code>_none_</code> for no stop
		 * words, or an array of stop words that can include <code>_smartcn_</code> to
		 * add the predefined list to custom stop words. Defaults to
		 * <code>_smartcn_</code>.
		 * <p>
		 * API name: {@code stopwords}
		 * <p>
		 * Adds all elements of <code>list</code> to <code>stopwords</code>.
		 */
		public final Builder stopwords(List<String> list) {
			this.stopwords = _listAddAll(this.stopwords, list);
			return this;
		}

		/**
		 * The stop words to remove. This filter supports only the
		 * <code>_smartcn_</code> predefined list. Use <code>_none_</code> for no stop
		 * words, or an array of stop words that can include <code>_smartcn_</code> to
		 * add the predefined list to custom stop words. Defaults to
		 * <code>_smartcn_</code>.
		 * <p>
		 * API name: {@code stopwords}
		 * <p>
		 * Adds one or more values to <code>stopwords</code>.
		 */
		public final Builder stopwords(String value, String... values) {
			this.stopwords = _listAdd(this.stopwords, value, values);
			return this;
		}

		/**
		 * The path to a file that contains a list of stop words to remove. This path
		 * must be absolute or relative to the <code>config</code> location, and the
		 * file must be UTF-8 encoded. Each stop word in the file must be separated by a
		 * line break.
		 * <p>
		 * API name: {@code stopwords_path}
		 */
		public final Builder stopwordsPath(@Nullable String value) {
			this.stopwordsPath = value;
			return this;
		}

		/**
		 * If <code>true</code>, stop word matching is case insensitive.
		 * <p>
		 * API name: {@code ignore_case}
		 */
		public final Builder ignoreCase(@Nullable Boolean value) {
			this.ignoreCase = value;
			return this;
		}

		/**
		 * If <code>true</code>, the last token of a stream is removed if it's a stop
		 * word.
		 * <p>
		 * API name: {@code remove_trailing}
		 */
		public final Builder removeTrailing(@Nullable Boolean value) {
			this.removeTrailing = value;
			return this;
		}

		@Override
		protected Builder self() {
			return this;
		}

		/**
		 * Builds a {@link SmartcnStopTokenFilter}.
		 *
		 * @throws NullPointerException
		 *             if some of the required fields are null.
		 */
		public SmartcnStopTokenFilter build() {
			_checkSingleUse();

			return new SmartcnStopTokenFilter(this);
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
	 * Json deserializer for {@link SmartcnStopTokenFilter}
	 */
	public static final JsonpDeserializer<SmartcnStopTokenFilter> _DESERIALIZER = ObjectBuilderDeserializer
			.lazy(Builder::new, SmartcnStopTokenFilter::setupSmartcnStopTokenFilterDeserializer);

	protected static void setupSmartcnStopTokenFilterDeserializer(
			ObjectDeserializer<SmartcnStopTokenFilter.Builder> op) {
		TokenFilterBase.setupTokenFilterBaseDeserializer(op);
		op.add(Builder::stopwords, JsonpDeserializer.arrayDeserializer(JsonpDeserializer.stringDeserializer()),
				"stopwords");
		op.add(Builder::stopwordsPath, JsonpDeserializer.stringDeserializer(), "stopwords_path");
		op.add(Builder::ignoreCase, JsonpDeserializer.booleanDeserializer(), "ignore_case");
		op.add(Builder::removeTrailing, JsonpDeserializer.booleanDeserializer(), "remove_trailing");

		op.ignore("type");
	}

}
