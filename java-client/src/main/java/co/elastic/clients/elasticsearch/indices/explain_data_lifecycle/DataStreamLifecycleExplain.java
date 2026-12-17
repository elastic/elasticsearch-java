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

package co.elastic.clients.elasticsearch.indices.explain_data_lifecycle;

import co.elastic.clients.elasticsearch._types.Time;
import co.elastic.clients.elasticsearch.indices.DataStreamLifecycleWithRollover;
import co.elastic.clients.json.JsonpDeserializable;
import co.elastic.clients.json.JsonpDeserializer;
import co.elastic.clients.json.JsonpMapper;
import co.elastic.clients.json.JsonpSerializable;
import co.elastic.clients.json.JsonpUtils;
import co.elastic.clients.json.ObjectBuilderDeserializer;
import co.elastic.clients.json.ObjectDeserializer;
import co.elastic.clients.util.ApiTypeHelper;
import co.elastic.clients.util.DateTime;
import co.elastic.clients.util.ObjectBuilder;
import co.elastic.clients.util.WithJsonObjectBuilderBase;
import jakarta.json.stream.JsonGenerator;
import java.lang.Boolean;
import java.lang.Long;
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

// typedef: indices.explain_data_lifecycle.DataStreamLifecycleExplain

/**
 *
 * @see <a href=
 *      "../../doc-files/api-spec.html#indices.explain_data_lifecycle.DataStreamLifecycleExplain">API
 *      specification</a>
 */
@JsonpDeserializable
public class DataStreamLifecycleExplain implements JsonpSerializable {
	private final String index;

	private final boolean managedByLifecycle;

	@Nullable
	private final Long indexCreationDateMillis;

	@Nullable
	private final Time timeSinceIndexCreation;

	@Nullable
	private final Long rolloverDateMillis;

	@Nullable
	private final Time timeSinceRollover;

	@Nullable
	private final DataStreamLifecycleWithRollover lifecycle;

	@Nullable
	private final Time generationTime;

	@Nullable
	private final String error;

	@Nullable
	private final String frozenTransitionStatus;

	@Nullable
	private final Long tailMergeDateMillis;

	@Nullable
	private final DateTime tailMergeDate;

	@Nullable
	private final String unmanagedReason;

	@Nullable
	private final Boolean minimumLifecycleEnabled;

	// ---------------------------------------------------------------------------------------------

	private DataStreamLifecycleExplain(Builder builder) {

		this.index = ApiTypeHelper.requireNonNull(builder.index, this, "index");
		this.managedByLifecycle = ApiTypeHelper.requireNonNull(builder.managedByLifecycle, this, "managedByLifecycle",
				false);
		this.indexCreationDateMillis = builder.indexCreationDateMillis;
		this.timeSinceIndexCreation = builder.timeSinceIndexCreation;
		this.rolloverDateMillis = builder.rolloverDateMillis;
		this.timeSinceRollover = builder.timeSinceRollover;
		this.lifecycle = builder.lifecycle;
		this.generationTime = builder.generationTime;
		this.error = builder.error;
		this.frozenTransitionStatus = builder.frozenTransitionStatus;
		this.tailMergeDateMillis = builder.tailMergeDateMillis;
		this.tailMergeDate = builder.tailMergeDate;
		this.unmanagedReason = builder.unmanagedReason;
		this.minimumLifecycleEnabled = builder.minimumLifecycleEnabled;

	}

	public static DataStreamLifecycleExplain of(Function<Builder, ObjectBuilder<DataStreamLifecycleExplain>> fn) {
		return fn.apply(new Builder()).build();
	}

	/**
	 * Required - API name: {@code index}
	 */
	public final String index() {
		return this.index;
	}

	/**
	 * Required - API name: {@code managed_by_lifecycle}
	 */
	public final boolean managedByLifecycle() {
		return this.managedByLifecycle;
	}

	/**
	 * API name: {@code index_creation_date_millis}
	 */
	@Nullable
	public final Long indexCreationDateMillis() {
		return this.indexCreationDateMillis;
	}

	/**
	 * API name: {@code time_since_index_creation}
	 */
	@Nullable
	public final Time timeSinceIndexCreation() {
		return this.timeSinceIndexCreation;
	}

	/**
	 * API name: {@code rollover_date_millis}
	 */
	@Nullable
	public final Long rolloverDateMillis() {
		return this.rolloverDateMillis;
	}

	/**
	 * API name: {@code time_since_rollover}
	 */
	@Nullable
	public final Time timeSinceRollover() {
		return this.timeSinceRollover;
	}

	/**
	 * API name: {@code lifecycle}
	 */
	@Nullable
	public final DataStreamLifecycleWithRollover lifecycle() {
		return this.lifecycle;
	}

	/**
	 * API name: {@code generation_time}
	 */
	@Nullable
	public final Time generationTime() {
		return this.generationTime;
	}

	/**
	 * API name: {@code error}
	 */
	@Nullable
	public final String error() {
		return this.error;
	}

	/**
	 * API name: {@code frozen_transition_status}
	 */
	@Nullable
	public final String frozenTransitionStatus() {
		return this.frozenTransitionStatus;
	}

	/**
	 * The date the index tail was last merged, in milliseconds since the epoch.
	 * <p>
	 * API name: {@code tail_merge_date_millis}
	 */
	@Nullable
	public final Long tailMergeDateMillis() {
		return this.tailMergeDateMillis;
	}

	/**
	 * The date the index tail was last merged. Only returned if the
	 * <code>human</code> query parameter is <code>true</code>.
	 * <p>
	 * API name: {@code tail_merge_date}
	 */
	@Nullable
	public final DateTime tailMergeDate() {
		return this.tailMergeDate;
	}

	/**
	 * API name: {@code unmanaged_reason}
	 */
	@Nullable
	public final String unmanagedReason() {
		return this.unmanagedReason;
	}

	/**
	 * API name: {@code minimum_lifecycle_enabled}
	 */
	@Nullable
	public final Boolean minimumLifecycleEnabled() {
		return this.minimumLifecycleEnabled;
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

		generator.writeKey("index");
		generator.write(this.index);

		generator.writeKey("managed_by_lifecycle");
		generator.write(this.managedByLifecycle);

		if (this.indexCreationDateMillis != null) {
			generator.writeKey("index_creation_date_millis");
			generator.write(this.indexCreationDateMillis);

		}
		if (this.timeSinceIndexCreation != null) {
			generator.writeKey("time_since_index_creation");
			this.timeSinceIndexCreation.serialize(generator, mapper);

		}
		if (this.rolloverDateMillis != null) {
			generator.writeKey("rollover_date_millis");
			generator.write(this.rolloverDateMillis);

		}
		if (this.timeSinceRollover != null) {
			generator.writeKey("time_since_rollover");
			this.timeSinceRollover.serialize(generator, mapper);

		}
		if (this.lifecycle != null) {
			generator.writeKey("lifecycle");
			this.lifecycle.serialize(generator, mapper);

		}
		if (this.generationTime != null) {
			generator.writeKey("generation_time");
			this.generationTime.serialize(generator, mapper);

		}
		if (this.error != null) {
			generator.writeKey("error");
			generator.write(this.error);

		}
		if (this.frozenTransitionStatus != null) {
			generator.writeKey("frozen_transition_status");
			generator.write(this.frozenTransitionStatus);

		}
		if (this.tailMergeDateMillis != null) {
			generator.writeKey("tail_merge_date_millis");
			generator.write(this.tailMergeDateMillis);

		}
		if (this.tailMergeDate != null) {
			generator.writeKey("tail_merge_date");
			this.tailMergeDate.serialize(generator, mapper);
		}
		if (this.unmanagedReason != null) {
			generator.writeKey("unmanaged_reason");
			generator.write(this.unmanagedReason);

		}
		if (this.minimumLifecycleEnabled != null) {
			generator.writeKey("minimum_lifecycle_enabled");
			generator.write(this.minimumLifecycleEnabled);

		}

	}

	@Override
	public String toString() {
		return JsonpUtils.toString(this);
	}

	// ---------------------------------------------------------------------------------------------

	/**
	 * Builder for {@link DataStreamLifecycleExplain}.
	 */

	public static class Builder extends WithJsonObjectBuilderBase<Builder>
			implements
				ObjectBuilder<DataStreamLifecycleExplain> {
		private String index;

		private Boolean managedByLifecycle;

		@Nullable
		private Long indexCreationDateMillis;

		@Nullable
		private Time timeSinceIndexCreation;

		@Nullable
		private Long rolloverDateMillis;

		@Nullable
		private Time timeSinceRollover;

		@Nullable
		private DataStreamLifecycleWithRollover lifecycle;

		@Nullable
		private Time generationTime;

		@Nullable
		private String error;

		@Nullable
		private String frozenTransitionStatus;

		@Nullable
		private Long tailMergeDateMillis;

		@Nullable
		private DateTime tailMergeDate;

		@Nullable
		private String unmanagedReason;

		@Nullable
		private Boolean minimumLifecycleEnabled;

		public Builder() {
		}
		private Builder(DataStreamLifecycleExplain instance) {
			this.index = instance.index;
			this.managedByLifecycle = instance.managedByLifecycle;
			this.indexCreationDateMillis = instance.indexCreationDateMillis;
			this.timeSinceIndexCreation = instance.timeSinceIndexCreation;
			this.rolloverDateMillis = instance.rolloverDateMillis;
			this.timeSinceRollover = instance.timeSinceRollover;
			this.lifecycle = instance.lifecycle;
			this.generationTime = instance.generationTime;
			this.error = instance.error;
			this.frozenTransitionStatus = instance.frozenTransitionStatus;
			this.tailMergeDateMillis = instance.tailMergeDateMillis;
			this.tailMergeDate = instance.tailMergeDate;
			this.unmanagedReason = instance.unmanagedReason;
			this.minimumLifecycleEnabled = instance.minimumLifecycleEnabled;

		}
		/**
		 * Required - API name: {@code index}
		 */
		public final Builder index(String value) {
			this.index = value;
			return this;
		}

		/**
		 * Required - API name: {@code managed_by_lifecycle}
		 */
		public final Builder managedByLifecycle(boolean value) {
			this.managedByLifecycle = value;
			return this;
		}

		/**
		 * API name: {@code index_creation_date_millis}
		 */
		public final Builder indexCreationDateMillis(@Nullable Long value) {
			this.indexCreationDateMillis = value;
			return this;
		}

		/**
		 * API name: {@code time_since_index_creation}
		 */
		public final Builder timeSinceIndexCreation(@Nullable Time value) {
			this.timeSinceIndexCreation = value;
			return this;
		}

		/**
		 * API name: {@code time_since_index_creation}
		 */
		public final Builder timeSinceIndexCreation(Function<Time.Builder, ObjectBuilder<Time>> fn) {
			return this.timeSinceIndexCreation(fn.apply(new Time.Builder()).build());
		}

		/**
		 * API name: {@code rollover_date_millis}
		 */
		public final Builder rolloverDateMillis(@Nullable Long value) {
			this.rolloverDateMillis = value;
			return this;
		}

		/**
		 * API name: {@code time_since_rollover}
		 */
		public final Builder timeSinceRollover(@Nullable Time value) {
			this.timeSinceRollover = value;
			return this;
		}

		/**
		 * API name: {@code time_since_rollover}
		 */
		public final Builder timeSinceRollover(Function<Time.Builder, ObjectBuilder<Time>> fn) {
			return this.timeSinceRollover(fn.apply(new Time.Builder()).build());
		}

		/**
		 * API name: {@code lifecycle}
		 */
		public final Builder lifecycle(@Nullable DataStreamLifecycleWithRollover value) {
			this.lifecycle = value;
			return this;
		}

		/**
		 * API name: {@code lifecycle}
		 */
		public final Builder lifecycle(
				Function<DataStreamLifecycleWithRollover.Builder, ObjectBuilder<DataStreamLifecycleWithRollover>> fn) {
			return this.lifecycle(fn.apply(new DataStreamLifecycleWithRollover.Builder()).build());
		}

		/**
		 * API name: {@code generation_time}
		 */
		public final Builder generationTime(@Nullable Time value) {
			this.generationTime = value;
			return this;
		}

		/**
		 * API name: {@code generation_time}
		 */
		public final Builder generationTime(Function<Time.Builder, ObjectBuilder<Time>> fn) {
			return this.generationTime(fn.apply(new Time.Builder()).build());
		}

		/**
		 * API name: {@code error}
		 */
		public final Builder error(@Nullable String value) {
			this.error = value;
			return this;
		}

		/**
		 * API name: {@code frozen_transition_status}
		 */
		public final Builder frozenTransitionStatus(@Nullable String value) {
			this.frozenTransitionStatus = value;
			return this;
		}

		/**
		 * The date the index tail was last merged, in milliseconds since the epoch.
		 * <p>
		 * API name: {@code tail_merge_date_millis}
		 */
		public final Builder tailMergeDateMillis(@Nullable Long value) {
			this.tailMergeDateMillis = value;
			return this;
		}

		/**
		 * The date the index tail was last merged. Only returned if the
		 * <code>human</code> query parameter is <code>true</code>.
		 * <p>
		 * API name: {@code tail_merge_date}
		 */
		public final Builder tailMergeDate(@Nullable DateTime value) {
			this.tailMergeDate = value;
			return this;
		}

		/**
		 * API name: {@code unmanaged_reason}
		 */
		public final Builder unmanagedReason(@Nullable String value) {
			this.unmanagedReason = value;
			return this;
		}

		/**
		 * API name: {@code minimum_lifecycle_enabled}
		 */
		public final Builder minimumLifecycleEnabled(@Nullable Boolean value) {
			this.minimumLifecycleEnabled = value;
			return this;
		}

		@Override
		protected Builder self() {
			return this;
		}

		/**
		 * Builds a {@link DataStreamLifecycleExplain}.
		 *
		 * @throws NullPointerException
		 *             if some of the required fields are null.
		 */
		public DataStreamLifecycleExplain build() {
			_checkSingleUse();

			return new DataStreamLifecycleExplain(this);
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
	 * Json deserializer for {@link DataStreamLifecycleExplain}
	 */
	public static final JsonpDeserializer<DataStreamLifecycleExplain> _DESERIALIZER = ObjectBuilderDeserializer
			.lazy(Builder::new, DataStreamLifecycleExplain::setupDataStreamLifecycleExplainDeserializer);

	protected static void setupDataStreamLifecycleExplainDeserializer(
			ObjectDeserializer<DataStreamLifecycleExplain.Builder> op) {

		op.add(Builder::index, JsonpDeserializer.stringDeserializer(), "index");
		op.add(Builder::managedByLifecycle, JsonpDeserializer.booleanDeserializer(), "managed_by_lifecycle");
		op.add(Builder::indexCreationDateMillis, JsonpDeserializer.longDeserializer(), "index_creation_date_millis");
		op.add(Builder::timeSinceIndexCreation, Time._DESERIALIZER, "time_since_index_creation");
		op.add(Builder::rolloverDateMillis, JsonpDeserializer.longDeserializer(), "rollover_date_millis");
		op.add(Builder::timeSinceRollover, Time._DESERIALIZER, "time_since_rollover");
		op.add(Builder::lifecycle, DataStreamLifecycleWithRollover._DESERIALIZER, "lifecycle");
		op.add(Builder::generationTime, Time._DESERIALIZER, "generation_time");
		op.add(Builder::error, JsonpDeserializer.stringDeserializer(), "error");
		op.add(Builder::frozenTransitionStatus, JsonpDeserializer.stringDeserializer(), "frozen_transition_status");
		op.add(Builder::tailMergeDateMillis, JsonpDeserializer.longDeserializer(), "tail_merge_date_millis");
		op.add(Builder::tailMergeDate, DateTime._DESERIALIZER, "tail_merge_date");
		op.add(Builder::unmanagedReason, JsonpDeserializer.stringDeserializer(), "unmanaged_reason");
		op.add(Builder::minimumLifecycleEnabled, JsonpDeserializer.booleanDeserializer(), "minimum_lifecycle_enabled");

	}

}
