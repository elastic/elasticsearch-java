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

import co.elastic.clients.json.JsonData;
import co.elastic.clients.json.JsonEnum;
import co.elastic.clients.json.JsonpDeserializable;
import co.elastic.clients.json.JsonpDeserializer;
import co.elastic.clients.json.JsonpMapper;
import co.elastic.clients.json.JsonpSerializable;
import co.elastic.clients.json.JsonpUtils;
import co.elastic.clients.json.ObjectBuilderDeserializer;
import co.elastic.clients.json.ObjectDeserializer;
import co.elastic.clients.util.ApiTypeHelper;
import co.elastic.clients.util.ObjectBuilder;
import co.elastic.clients.util.OpenTaggedUnion;
import co.elastic.clients.util.TaggedUnionUtils;
import co.elastic.clients.util.WithJsonObjectBuilderBase;
import jakarta.json.stream.JsonGenerator;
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

// typedef: _types.analysis.TokenizerDefinition

/**
 *
 * @see <a href=
 *      "../../doc-files/api-spec.html#_types.analysis.TokenizerDefinition">API
 *      specification</a>
 */
@JsonpDeserializable
public class TokenizerDefinition implements OpenTaggedUnion<TokenizerDefinition.Kind, Object>, JsonpSerializable {

	/**
	 * {@link TokenizerDefinition} variant kinds.
	 * 
	 * @see <a href=
	 *      "../../doc-files/api-spec.html#_types.analysis.TokenizerDefinition">API
	 *      specification</a>
	 */

	public enum Kind implements JsonEnum {
		CharGroup("char_group"),

		Classic("classic"),

		EdgeNgram("edge_ngram"),

		IcuTokenizer("icu_tokenizer"),

		Keyword("keyword"),

		KuromojiTokenizer("kuromoji_tokenizer"),

		Letter("letter"),

		Lowercase("lowercase"),

		Ngram("ngram"),

		NoriTokenizer("nori_tokenizer"),

		PathHierarchy("path_hierarchy"),

		Pattern("pattern"),

		SimplePatternSplit("simple_pattern_split"),

		SimplePattern("simple_pattern"),

		SmartcnSentence("smartcn_sentence"),

		SmartcnTokenizer("smartcn_tokenizer"),

		Standard("standard"),

		Thai("thai"),

		UaxUrlEmail("uax_url_email"),

		Whitespace("whitespace"),

		/** A custom {@code TokenizerDefinition} defined by a plugin */
		_Custom(null)

		;

		private final String jsonValue;

		Kind(String jsonValue) {
			this.jsonValue = jsonValue;
		}

		public String jsonValue() {
			return this.jsonValue;
		}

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

	public TokenizerDefinition(TokenizerDefinitionVariant value) {

		this._kind = ApiTypeHelper.requireNonNull(value._tokenizerDefinitionKind(), this, "<variant kind>");
		this._value = ApiTypeHelper.requireNonNull(value, this, "<variant value>");
		this._customKind = null;

	}

	private TokenizerDefinition(Builder builder) {

		this._kind = ApiTypeHelper.requireNonNull(builder._kind, builder, "<variant kind>");
		this._value = ApiTypeHelper.requireNonNull(builder._value, builder, "<variant value>");
		this._customKind = builder._customKind;

	}

	public static TokenizerDefinition of(Function<Builder, ObjectBuilder<TokenizerDefinition>> fn) {
		return fn.apply(new Builder()).build();
	}

	/**
	 * Build a custom plugin-defined {@code TokenizerDefinition}, given its kind and
	 * some JSON data
	 */
	public TokenizerDefinition(String kind, JsonData value) {
		this._kind = Kind._Custom;
		this._value = value;
		this._customKind = kind;
	}

	/**
	 * Is this variant instance of kind {@code char_group}?
	 */
	public boolean isCharGroup() {
		return _kind == Kind.CharGroup;
	}

	/**
	 * Get the {@code char_group} variant value.
	 *
	 * @throws IllegalStateException
	 *             if the current variant is not of the {@code char_group} kind.
	 */
	public CharGroupTokenizer charGroup() {
		return TaggedUnionUtils.get(this, Kind.CharGroup);
	}

	/**
	 * Is this variant instance of kind {@code classic}?
	 */
	public boolean isClassic() {
		return _kind == Kind.Classic;
	}

	/**
	 * Get the {@code classic} variant value.
	 *
	 * @throws IllegalStateException
	 *             if the current variant is not of the {@code classic} kind.
	 */
	public ClassicTokenizer classic() {
		return TaggedUnionUtils.get(this, Kind.Classic);
	}

	/**
	 * Is this variant instance of kind {@code edge_ngram}?
	 */
	public boolean isEdgeNgram() {
		return _kind == Kind.EdgeNgram;
	}

	/**
	 * Get the {@code edge_ngram} variant value.
	 *
	 * @throws IllegalStateException
	 *             if the current variant is not of the {@code edge_ngram} kind.
	 */
	public EdgeNGramTokenizer edgeNgram() {
		return TaggedUnionUtils.get(this, Kind.EdgeNgram);
	}

	/**
	 * Is this variant instance of kind {@code icu_tokenizer}?
	 */
	public boolean isIcuTokenizer() {
		return _kind == Kind.IcuTokenizer;
	}

	/**
	 * Get the {@code icu_tokenizer} variant value.
	 *
	 * @throws IllegalStateException
	 *             if the current variant is not of the {@code icu_tokenizer} kind.
	 */
	public IcuTokenizer icuTokenizer() {
		return TaggedUnionUtils.get(this, Kind.IcuTokenizer);
	}

	/**
	 * Is this variant instance of kind {@code keyword}?
	 */
	public boolean isKeyword() {
		return _kind == Kind.Keyword;
	}

	/**
	 * Get the {@code keyword} variant value.
	 *
	 * @throws IllegalStateException
	 *             if the current variant is not of the {@code keyword} kind.
	 */
	public KeywordTokenizer keyword() {
		return TaggedUnionUtils.get(this, Kind.Keyword);
	}

	/**
	 * Is this variant instance of kind {@code kuromoji_tokenizer}?
	 */
	public boolean isKuromojiTokenizer() {
		return _kind == Kind.KuromojiTokenizer;
	}

	/**
	 * Get the {@code kuromoji_tokenizer} variant value.
	 *
	 * @throws IllegalStateException
	 *             if the current variant is not of the {@code kuromoji_tokenizer}
	 *             kind.
	 */
	public KuromojiTokenizer kuromojiTokenizer() {
		return TaggedUnionUtils.get(this, Kind.KuromojiTokenizer);
	}

	/**
	 * Is this variant instance of kind {@code letter}?
	 */
	public boolean isLetter() {
		return _kind == Kind.Letter;
	}

	/**
	 * Get the {@code letter} variant value.
	 *
	 * @throws IllegalStateException
	 *             if the current variant is not of the {@code letter} kind.
	 */
	public LetterTokenizer letter() {
		return TaggedUnionUtils.get(this, Kind.Letter);
	}

	/**
	 * Is this variant instance of kind {@code lowercase}?
	 */
	public boolean isLowercase() {
		return _kind == Kind.Lowercase;
	}

	/**
	 * Get the {@code lowercase} variant value.
	 *
	 * @throws IllegalStateException
	 *             if the current variant is not of the {@code lowercase} kind.
	 */
	public LowercaseTokenizer lowercase() {
		return TaggedUnionUtils.get(this, Kind.Lowercase);
	}

	/**
	 * Is this variant instance of kind {@code ngram}?
	 */
	public boolean isNgram() {
		return _kind == Kind.Ngram;
	}

	/**
	 * Get the {@code ngram} variant value.
	 *
	 * @throws IllegalStateException
	 *             if the current variant is not of the {@code ngram} kind.
	 */
	public NGramTokenizer ngram() {
		return TaggedUnionUtils.get(this, Kind.Ngram);
	}

	/**
	 * Is this variant instance of kind {@code nori_tokenizer}?
	 */
	public boolean isNoriTokenizer() {
		return _kind == Kind.NoriTokenizer;
	}

	/**
	 * Get the {@code nori_tokenizer} variant value.
	 *
	 * @throws IllegalStateException
	 *             if the current variant is not of the {@code nori_tokenizer} kind.
	 */
	public NoriTokenizer noriTokenizer() {
		return TaggedUnionUtils.get(this, Kind.NoriTokenizer);
	}

	/**
	 * Is this variant instance of kind {@code path_hierarchy}?
	 */
	public boolean isPathHierarchy() {
		return _kind == Kind.PathHierarchy;
	}

	/**
	 * Get the {@code path_hierarchy} variant value.
	 *
	 * @throws IllegalStateException
	 *             if the current variant is not of the {@code path_hierarchy} kind.
	 */
	public PathHierarchyTokenizer pathHierarchy() {
		return TaggedUnionUtils.get(this, Kind.PathHierarchy);
	}

	/**
	 * Is this variant instance of kind {@code pattern}?
	 */
	public boolean isPattern() {
		return _kind == Kind.Pattern;
	}

	/**
	 * Get the {@code pattern} variant value.
	 *
	 * @throws IllegalStateException
	 *             if the current variant is not of the {@code pattern} kind.
	 */
	public PatternTokenizer pattern() {
		return TaggedUnionUtils.get(this, Kind.Pattern);
	}

	/**
	 * Is this variant instance of kind {@code simple_pattern_split}?
	 */
	public boolean isSimplePatternSplit() {
		return _kind == Kind.SimplePatternSplit;
	}

	/**
	 * Get the {@code simple_pattern_split} variant value.
	 *
	 * @throws IllegalStateException
	 *             if the current variant is not of the {@code simple_pattern_split}
	 *             kind.
	 */
	public SimplePatternSplitTokenizer simplePatternSplit() {
		return TaggedUnionUtils.get(this, Kind.SimplePatternSplit);
	}

	/**
	 * Is this variant instance of kind {@code simple_pattern}?
	 */
	public boolean isSimplePattern() {
		return _kind == Kind.SimplePattern;
	}

	/**
	 * Get the {@code simple_pattern} variant value.
	 *
	 * @throws IllegalStateException
	 *             if the current variant is not of the {@code simple_pattern} kind.
	 */
	public SimplePatternTokenizer simplePattern() {
		return TaggedUnionUtils.get(this, Kind.SimplePattern);
	}

	/**
	 * Is this variant instance of kind {@code smartcn_sentence}?
	 */
	public boolean isSmartcnSentence() {
		return _kind == Kind.SmartcnSentence;
	}

	/**
	 * Get the {@code smartcn_sentence} variant value.
	 *
	 * @throws IllegalStateException
	 *             if the current variant is not of the {@code smartcn_sentence}
	 *             kind.
	 */
	public SmartcnSentenceTokenizer smartcnSentence() {
		return TaggedUnionUtils.get(this, Kind.SmartcnSentence);
	}

	/**
	 * Is this variant instance of kind {@code smartcn_tokenizer}?
	 */
	public boolean isSmartcnTokenizer() {
		return _kind == Kind.SmartcnTokenizer;
	}

	/**
	 * Get the {@code smartcn_tokenizer} variant value.
	 *
	 * @throws IllegalStateException
	 *             if the current variant is not of the {@code smartcn_tokenizer}
	 *             kind.
	 */
	public SmartcnTokenizer smartcnTokenizer() {
		return TaggedUnionUtils.get(this, Kind.SmartcnTokenizer);
	}

	/**
	 * Is this variant instance of kind {@code standard}?
	 */
	public boolean isStandard() {
		return _kind == Kind.Standard;
	}

	/**
	 * Get the {@code standard} variant value.
	 *
	 * @throws IllegalStateException
	 *             if the current variant is not of the {@code standard} kind.
	 */
	public StandardTokenizer standard() {
		return TaggedUnionUtils.get(this, Kind.Standard);
	}

	/**
	 * Is this variant instance of kind {@code thai}?
	 */
	public boolean isThai() {
		return _kind == Kind.Thai;
	}

	/**
	 * Get the {@code thai} variant value.
	 *
	 * @throws IllegalStateException
	 *             if the current variant is not of the {@code thai} kind.
	 */
	public ThaiTokenizer thai() {
		return TaggedUnionUtils.get(this, Kind.Thai);
	}

	/**
	 * Is this variant instance of kind {@code uax_url_email}?
	 */
	public boolean isUaxUrlEmail() {
		return _kind == Kind.UaxUrlEmail;
	}

	/**
	 * Get the {@code uax_url_email} variant value.
	 *
	 * @throws IllegalStateException
	 *             if the current variant is not of the {@code uax_url_email} kind.
	 */
	public UaxEmailUrlTokenizer uaxUrlEmail() {
		return TaggedUnionUtils.get(this, Kind.UaxUrlEmail);
	}

	/**
	 * Is this variant instance of kind {@code whitespace}?
	 */
	public boolean isWhitespace() {
		return _kind == Kind.Whitespace;
	}

	/**
	 * Get the {@code whitespace} variant value.
	 *
	 * @throws IllegalStateException
	 *             if the current variant is not of the {@code whitespace} kind.
	 */
	public WhitespaceTokenizer whitespace() {
		return TaggedUnionUtils.get(this, Kind.Whitespace);
	}

	@Nullable
	private final String _customKind;

	/**
	 * Is this a custom {@code TokenizerDefinition} defined by a plugin?
	 */
	public boolean _isCustom() {
		return _kind == Kind._Custom;
	}

	/**
	 * Get the actual kind when {@code _kind()} equals {@link Kind#_Custom}
	 * (plugin-defined variant).
	 */
	@Nullable
	public final String _customKind() {
		return _customKind;
	}

	/**
	 * Get the custom plugin-defined variant value.
	 *
	 * @throws IllegalStateException
	 *             if the current variant is not {@link Kind#_Custom}.
	 */
	public JsonData _custom() {
		return TaggedUnionUtils.get(this, Kind._Custom);
	}

	@Override
	public void serialize(JsonGenerator generator, JsonpMapper mapper) {

		mapper.serialize(_value, generator);

	}

	@Override
	public String toString() {
		return JsonpUtils.toString(this);
	}

	public static class Builder extends WithJsonObjectBuilderBase<Builder>
			implements
				ObjectBuilder<TokenizerDefinition> {
		private Kind _kind;
		private Object _value;
		private String _customKind;

		@Override
		protected Builder self() {
			return this;
		}
		public ObjectBuilder<TokenizerDefinition> charGroup(CharGroupTokenizer v) {
			this._kind = Kind.CharGroup;
			this._value = v;
			return this;
		}

		public ObjectBuilder<TokenizerDefinition> charGroup(
				Function<CharGroupTokenizer.Builder, ObjectBuilder<CharGroupTokenizer>> fn) {
			return this.charGroup(fn.apply(new CharGroupTokenizer.Builder()).build());
		}

		public ObjectBuilder<TokenizerDefinition> classic(ClassicTokenizer v) {
			this._kind = Kind.Classic;
			this._value = v;
			return this;
		}

		public ObjectBuilder<TokenizerDefinition> classic(
				Function<ClassicTokenizer.Builder, ObjectBuilder<ClassicTokenizer>> fn) {
			return this.classic(fn.apply(new ClassicTokenizer.Builder()).build());
		}

		public ObjectBuilder<TokenizerDefinition> edgeNgram(EdgeNGramTokenizer v) {
			this._kind = Kind.EdgeNgram;
			this._value = v;
			return this;
		}

		public ObjectBuilder<TokenizerDefinition> edgeNgram(
				Function<EdgeNGramTokenizer.Builder, ObjectBuilder<EdgeNGramTokenizer>> fn) {
			return this.edgeNgram(fn.apply(new EdgeNGramTokenizer.Builder()).build());
		}

		public ObjectBuilder<TokenizerDefinition> icuTokenizer(IcuTokenizer v) {
			this._kind = Kind.IcuTokenizer;
			this._value = v;
			return this;
		}

		public ObjectBuilder<TokenizerDefinition> icuTokenizer(
				Function<IcuTokenizer.Builder, ObjectBuilder<IcuTokenizer>> fn) {
			return this.icuTokenizer(fn.apply(new IcuTokenizer.Builder()).build());
		}

		public ObjectBuilder<TokenizerDefinition> keyword(KeywordTokenizer v) {
			this._kind = Kind.Keyword;
			this._value = v;
			return this;
		}

		public ObjectBuilder<TokenizerDefinition> keyword(
				Function<KeywordTokenizer.Builder, ObjectBuilder<KeywordTokenizer>> fn) {
			return this.keyword(fn.apply(new KeywordTokenizer.Builder()).build());
		}

		public ObjectBuilder<TokenizerDefinition> kuromojiTokenizer(KuromojiTokenizer v) {
			this._kind = Kind.KuromojiTokenizer;
			this._value = v;
			return this;
		}

		public ObjectBuilder<TokenizerDefinition> kuromojiTokenizer(
				Function<KuromojiTokenizer.Builder, ObjectBuilder<KuromojiTokenizer>> fn) {
			return this.kuromojiTokenizer(fn.apply(new KuromojiTokenizer.Builder()).build());
		}

		public ObjectBuilder<TokenizerDefinition> letter(LetterTokenizer v) {
			this._kind = Kind.Letter;
			this._value = v;
			return this;
		}

		public ObjectBuilder<TokenizerDefinition> letter(
				Function<LetterTokenizer.Builder, ObjectBuilder<LetterTokenizer>> fn) {
			return this.letter(fn.apply(new LetterTokenizer.Builder()).build());
		}

		public ObjectBuilder<TokenizerDefinition> lowercase(LowercaseTokenizer v) {
			this._kind = Kind.Lowercase;
			this._value = v;
			return this;
		}

		public ObjectBuilder<TokenizerDefinition> lowercase(
				Function<LowercaseTokenizer.Builder, ObjectBuilder<LowercaseTokenizer>> fn) {
			return this.lowercase(fn.apply(new LowercaseTokenizer.Builder()).build());
		}

		public ObjectBuilder<TokenizerDefinition> ngram(NGramTokenizer v) {
			this._kind = Kind.Ngram;
			this._value = v;
			return this;
		}

		public ObjectBuilder<TokenizerDefinition> ngram(
				Function<NGramTokenizer.Builder, ObjectBuilder<NGramTokenizer>> fn) {
			return this.ngram(fn.apply(new NGramTokenizer.Builder()).build());
		}

		public ObjectBuilder<TokenizerDefinition> noriTokenizer(NoriTokenizer v) {
			this._kind = Kind.NoriTokenizer;
			this._value = v;
			return this;
		}

		public ObjectBuilder<TokenizerDefinition> noriTokenizer(
				Function<NoriTokenizer.Builder, ObjectBuilder<NoriTokenizer>> fn) {
			return this.noriTokenizer(fn.apply(new NoriTokenizer.Builder()).build());
		}

		public ObjectBuilder<TokenizerDefinition> pathHierarchy(PathHierarchyTokenizer v) {
			this._kind = Kind.PathHierarchy;
			this._value = v;
			return this;
		}

		public ObjectBuilder<TokenizerDefinition> pathHierarchy(
				Function<PathHierarchyTokenizer.Builder, ObjectBuilder<PathHierarchyTokenizer>> fn) {
			return this.pathHierarchy(fn.apply(new PathHierarchyTokenizer.Builder()).build());
		}

		public ObjectBuilder<TokenizerDefinition> pattern(PatternTokenizer v) {
			this._kind = Kind.Pattern;
			this._value = v;
			return this;
		}

		public ObjectBuilder<TokenizerDefinition> pattern(
				Function<PatternTokenizer.Builder, ObjectBuilder<PatternTokenizer>> fn) {
			return this.pattern(fn.apply(new PatternTokenizer.Builder()).build());
		}

		public ObjectBuilder<TokenizerDefinition> simplePatternSplit(SimplePatternSplitTokenizer v) {
			this._kind = Kind.SimplePatternSplit;
			this._value = v;
			return this;
		}

		public ObjectBuilder<TokenizerDefinition> simplePatternSplit(
				Function<SimplePatternSplitTokenizer.Builder, ObjectBuilder<SimplePatternSplitTokenizer>> fn) {
			return this.simplePatternSplit(fn.apply(new SimplePatternSplitTokenizer.Builder()).build());
		}

		public ObjectBuilder<TokenizerDefinition> simplePattern(SimplePatternTokenizer v) {
			this._kind = Kind.SimplePattern;
			this._value = v;
			return this;
		}

		public ObjectBuilder<TokenizerDefinition> simplePattern(
				Function<SimplePatternTokenizer.Builder, ObjectBuilder<SimplePatternTokenizer>> fn) {
			return this.simplePattern(fn.apply(new SimplePatternTokenizer.Builder()).build());
		}

		public ObjectBuilder<TokenizerDefinition> smartcnSentence(SmartcnSentenceTokenizer v) {
			this._kind = Kind.SmartcnSentence;
			this._value = v;
			return this;
		}

		public ObjectBuilder<TokenizerDefinition> smartcnSentence(
				Function<SmartcnSentenceTokenizer.Builder, ObjectBuilder<SmartcnSentenceTokenizer>> fn) {
			return this.smartcnSentence(fn.apply(new SmartcnSentenceTokenizer.Builder()).build());
		}

		public ObjectBuilder<TokenizerDefinition> smartcnTokenizer(SmartcnTokenizer v) {
			this._kind = Kind.SmartcnTokenizer;
			this._value = v;
			return this;
		}

		public ObjectBuilder<TokenizerDefinition> smartcnTokenizer(
				Function<SmartcnTokenizer.Builder, ObjectBuilder<SmartcnTokenizer>> fn) {
			return this.smartcnTokenizer(fn.apply(new SmartcnTokenizer.Builder()).build());
		}

		public ObjectBuilder<TokenizerDefinition> standard(StandardTokenizer v) {
			this._kind = Kind.Standard;
			this._value = v;
			return this;
		}

		public ObjectBuilder<TokenizerDefinition> standard(
				Function<StandardTokenizer.Builder, ObjectBuilder<StandardTokenizer>> fn) {
			return this.standard(fn.apply(new StandardTokenizer.Builder()).build());
		}

		public ObjectBuilder<TokenizerDefinition> thai(ThaiTokenizer v) {
			this._kind = Kind.Thai;
			this._value = v;
			return this;
		}

		public ObjectBuilder<TokenizerDefinition> thai(
				Function<ThaiTokenizer.Builder, ObjectBuilder<ThaiTokenizer>> fn) {
			return this.thai(fn.apply(new ThaiTokenizer.Builder()).build());
		}

		public ObjectBuilder<TokenizerDefinition> uaxUrlEmail(UaxEmailUrlTokenizer v) {
			this._kind = Kind.UaxUrlEmail;
			this._value = v;
			return this;
		}

		public ObjectBuilder<TokenizerDefinition> uaxUrlEmail(
				Function<UaxEmailUrlTokenizer.Builder, ObjectBuilder<UaxEmailUrlTokenizer>> fn) {
			return this.uaxUrlEmail(fn.apply(new UaxEmailUrlTokenizer.Builder()).build());
		}

		public ObjectBuilder<TokenizerDefinition> whitespace(WhitespaceTokenizer v) {
			this._kind = Kind.Whitespace;
			this._value = v;
			return this;
		}

		public ObjectBuilder<TokenizerDefinition> whitespace(
				Function<WhitespaceTokenizer.Builder, ObjectBuilder<WhitespaceTokenizer>> fn) {
			return this.whitespace(fn.apply(new WhitespaceTokenizer.Builder()).build());
		}

		/**
		 * Define this {@code TokenizerDefinition} as a plugin-defined variant.
		 *
		 * @param name
		 *            the plugin-defined identifier
		 * @param data
		 *            the data for this custom {@code TokenizerDefinition}. It is
		 *            converted internally to {@link JsonData}.
		 */
		public ObjectBuilder<TokenizerDefinition> _custom(String name, Object data) {
			this._kind = Kind._Custom;
			this._customKind = name;
			this._value = JsonData.of(data);
			return this;
		}

		public TokenizerDefinition build() {
			_checkSingleUse();
			return new TokenizerDefinition(this);
		}

	}

	protected static void setupTokenizerDefinitionDeserializer(ObjectDeserializer<Builder> op) {

		op.add(Builder::charGroup, CharGroupTokenizer._DESERIALIZER, "char_group");
		op.add(Builder::classic, ClassicTokenizer._DESERIALIZER, "classic");
		op.add(Builder::edgeNgram, EdgeNGramTokenizer._DESERIALIZER, "edge_ngram");
		op.add(Builder::icuTokenizer, IcuTokenizer._DESERIALIZER, "icu_tokenizer");
		op.add(Builder::keyword, KeywordTokenizer._DESERIALIZER, "keyword");
		op.add(Builder::kuromojiTokenizer, KuromojiTokenizer._DESERIALIZER, "kuromoji_tokenizer");
		op.add(Builder::letter, LetterTokenizer._DESERIALIZER, "letter");
		op.add(Builder::lowercase, LowercaseTokenizer._DESERIALIZER, "lowercase");
		op.add(Builder::ngram, NGramTokenizer._DESERIALIZER, "ngram");
		op.add(Builder::noriTokenizer, NoriTokenizer._DESERIALIZER, "nori_tokenizer");
		op.add(Builder::pathHierarchy, PathHierarchyTokenizer._DESERIALIZER, "path_hierarchy");
		op.add(Builder::pattern, PatternTokenizer._DESERIALIZER, "pattern");
		op.add(Builder::simplePatternSplit, SimplePatternSplitTokenizer._DESERIALIZER, "simple_pattern_split");
		op.add(Builder::simplePattern, SimplePatternTokenizer._DESERIALIZER, "simple_pattern");
		op.add(Builder::smartcnSentence, SmartcnSentenceTokenizer._DESERIALIZER, "smartcn_sentence");
		op.add(Builder::smartcnTokenizer, SmartcnTokenizer._DESERIALIZER, "smartcn_tokenizer");
		op.add(Builder::standard, StandardTokenizer._DESERIALIZER, "standard");
		op.add(Builder::thai, ThaiTokenizer._DESERIALIZER, "thai");
		op.add(Builder::uaxUrlEmail, UaxEmailUrlTokenizer._DESERIALIZER, "uax_url_email");
		op.add(Builder::whitespace, WhitespaceTokenizer._DESERIALIZER, "whitespace");

		op.setUnknownFieldHandler((builder, name, parser, mapper) -> {
			JsonpUtils.ensureCustomVariantsAllowed(parser, mapper);
			builder._custom(name, JsonData._DESERIALIZER.deserialize(parser, mapper));
		});

		op.setTypeProperty("type", null);

	}

	public static final JsonpDeserializer<TokenizerDefinition> _DESERIALIZER = ObjectBuilderDeserializer
			.lazy(Builder::new, TokenizerDefinition::setupTokenizerDefinitionDeserializer, Builder::build);
}
