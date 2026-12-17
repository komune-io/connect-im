package io.komune.im.apikey.domain.query

import f2.dsl.cqrs.Query
import f2.dsl.fnc.F2Function
import io.komune.im.commons.model.OrganizationId
import kotlin.js.JsExport
import kotlin.js.JsName

/**
 * Get a page of apikeys.
 * @d2 function
 * @parent [io.komune.im.apikey.domain.D2ApiKeyPage]
 * @order 30
 */
typealias ApiKeyPageFunction = F2Function<ApiKeyPageQuery, ApiKeyPageResult>

/**
 * @d2 query
 * @parent [ApiKeyPageFunction]
 */
@JsExport
@JsName("ApiKeyPageQueryDTO")
interface ApiKeyPageQueryDTO : Query {
    /**
     * Search string filtering on the name of the apikey.
     * @example "Komune"
     */
    val search: String?
    val organizationId: OrganizationId?

    /**
     * Role filter.
     */
    val role: String?

    /**
     * Arbitrary attributes filter.
     */
    val attributes: Map<String, String>?

    /**
     * If false, filter out the disabled apikeys.
     * @example false
     * @default false
     */
    val withDisabled: Boolean?

    /**
     * Maximum number of apikeys to fetch.
     * @example 10
     * @default 10
     */
    val limit: Int?

    /**
     * Index of the first apikey.
     * @example 0
     * @default 0
     */
    val offset: Int?
}
