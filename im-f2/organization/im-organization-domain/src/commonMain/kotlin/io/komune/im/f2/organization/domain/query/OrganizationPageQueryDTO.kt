package io.komune.im.f2.organization.domain.query

import f2.dsl.cqrs.Query
import f2.dsl.fnc.F2Function
import kotlin.js.JsExport

/**
 * Get a page of organizations.
 * @d2 function
 * @parent [io.komune.im.f2.organization.domain.D2OrganizationPage]
 * @order 30
 */
typealias OrganizationPageFunction = F2Function<OrganizationPageQuery, OrganizationPageResult>

/**
 * @d2 query
 * @parent [OrganizationPageFunction]
 */
@JsExport
interface OrganizationPageQueryDTO: Query {
    /**
     * Search string filtering on the name of the organization.
     * @example "Komune"
     */
    val name: String?

    /**
     * Role filter.
     */
    val role: String?

    val roles: List<String>?

    /**
     * Arbitrary attributes filter.
     */
    val attributes: Map<String, String>?

    /**
     * Status filter. See [OrganizationStatus][io.komune.im.f2.organization.domain.model.OrganizationStatus]
     */
    val status: List<String>?

    /**
     * If false, filter out the disabled organizations. (default: false)
     * @example false
     */
    val withDisabled: Boolean?
    val offset: Int?
    val limit: Int?
}
