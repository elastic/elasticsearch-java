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

import co.elastic.clients.json.JsonEnum;
import co.elastic.clients.json.JsonpDeserializable;
import co.elastic.clients.json.JsonpDeserializer;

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

/**
 *
 * @see <a href="../doc-files/api-spec.html#esql._types.EsqlUnmappedFields">API
 *      specification</a>
 */
@JsonpDeserializable
public enum EsqlUnmappedFields implements JsonEnum {
	/**
	 * A query that references a fully unmapped field fails.
	 */
	Default("DEFAULT"),

	/**
	 * A referenced unmapped field is treated as <code>null</code>.
	 */
	Nullify("NULLIFY"),

	/**
	 * Referenced unmapped fields are loaded from <code>_source</code> as
	 * <code>keyword</code>. Partially mapped fields are also loaded from
	 * <code>_source</code> in the indices where they are unmapped.
	 */
	Load("LOAD"),

	/**
	 * Does everything <code>LOAD</code> does, and also returns all unmapped fields
	 * in a single <code>_unmapped_fields</code> column.
	 */
	LoadAll("LOAD_ALL"),

	;

	private final String jsonValue;

	EsqlUnmappedFields(String jsonValue) {
		this.jsonValue = jsonValue;
	}

	public String jsonValue() {
		return this.jsonValue;
	}

	public static final JsonEnum.Deserializer<EsqlUnmappedFields> _DESERIALIZER = new JsonEnum.Deserializer<>(
			EsqlUnmappedFields.values());
}
