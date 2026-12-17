package io.komune.im.apikey.domain.query

import f2.dsl.cqrs.Query
import f2.dsl.fnc.F2Function
import io.komune.im.apikey.domain.model.ApiKeyId
import kotlin.js.JsExport
import kotlin.js.JsName

/**
 * Get an apikey by ID.
 * @d2 function
 * @parent [io.komune.im.apikey.domain.D2ApiKeyPage]
 * @order 10
 */
typealias ApiKeyGetFunction = F2Function<ApiKeyGetQuery, ApiKeyGetResult>

/**
 * @d2 query
 * @parent [ApiKeyGetFunction]
 */
@JsExport
@JsName("ApiKeyGetQueryDTO")
interface ApiKeyGetQueryDTO: Query {
    /**
     * Id of the API key to get.
     */
    val id: ApiKeyId
}
