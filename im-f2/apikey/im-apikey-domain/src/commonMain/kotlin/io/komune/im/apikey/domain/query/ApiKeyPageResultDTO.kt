package io.komune.im.apikey.domain.query

import f2.dsl.cqrs.page.PageDTO
import io.komune.im.apikey.domain.model.ApiKeyDTO
import kotlin.js.JsExport
import kotlin.js.JsName

/**
 * @d2 result
 * @parent [ApiKeyPageFunction]
 */
@JsExport
@JsName("ApiKeyPageResultDTO")
interface ApiKeyPageResultDTO : PageDTO<ApiKeyDTO> {
    /**
     * List of apikeys satisfying the requesting filters.
     * The size of the list is lesser or equal than the requested limit.
     */
    override val items: List<ApiKeyDTO>

    /**
     * The total amount of apikeys satisfying the requesting filters.
     * @example 38
     */
    override val total: Int
}
