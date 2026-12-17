package io.komune.im.apikey.domain.query

import f2.dsl.cqrs.Event
import io.komune.im.apikey.domain.model.ApiKeyDTO
import kotlin.js.JsExport
import kotlin.js.JsName

/**
 * @d2 result
 * @parent [ApiKeyGetFunction]
 */
@JsExport
@JsName("ApiKeyGetResultDTO")
interface ApiKeyGetResultDTO: Event {
    /**
     * The API key matching the id, or null if it does not exist.
     */
    val item: ApiKeyDTO?
}
