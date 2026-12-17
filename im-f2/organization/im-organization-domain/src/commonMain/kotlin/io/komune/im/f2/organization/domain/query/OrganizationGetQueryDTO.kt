package io.komune.im.f2.organization.domain.query

import f2.dsl.cqrs.Query
import f2.dsl.fnc.F2Function
import io.komune.im.commons.model.OrganizationId
import kotlin.js.JsExport

/**
 * Get an organization by ID.
 * @d2 function
 * @parent [io.komune.im.f2.organization.domain.D2OrganizationPage]
 * @order 10
 */
typealias OrganizationGetFunction = F2Function<OrganizationGetQuery, OrganizationGetResult>

/**
 * @d2 query
 * @parent [OrganizationGetFunction]
 */
@JsExport
interface OrganizationGetQueryDTO: Query {
    /**
     * Id of the organization to get.
     */
    val id: OrganizationId
}
