package io.komune.im.f2.user.domain.query

import f2.dsl.cqrs.Query
import f2.dsl.fnc.F2Function
import io.komune.im.commons.model.OrganizationId
import kotlin.js.JsExport
import kotlin.js.JsName

/**
 * Get a page of users.
 * @d2 function
 * @parent [io.komune.im.f2.user.domain.D2UserPage]
 * @order 30
 */
typealias UserPageFunction = F2Function<UserPageQuery, UserPageResult>

/**
 * @d2 query
 * @parent [UserPageFunction]
 */
@JsExport
@JsName("UserPageQueryDTO")
interface UserPageQueryDTO: Query {
    /**
     * Filter on user organization id.
     * @default null
     */
    val organizationId: OrganizationId?

    /**
     * Filter on user organization name.
     * @default null
     */
    val organizationName: String?

    /**
     * Search string filtering on the firstname and lastname of the user. Case insensitive.
     * @example "john"
     * @default null
     */
    val name: String?

    /**
     * Search string filtering on the email of the user. Case insensitive.
     * @example "john"
     * @default null
     */
    val email: String?

    /**
     * Filter on user roles.
     * @default null
     */
    val role: String?

    /**
     * Filter on user roles.
     * @example [["tr_orchestrator_admin"]]
     * @default null
     */
    val roles: List<String>?

    /**
     * Arbitrary attributes filter.
     * @example [io.komune.im.f2.user.domain.model.UserDTO.attributes]
     * @default null
     */
    val attributes: Map<String, String>?

    /**
     * If false, filter out the disabled users.
     * @default false
     */
    val withDisabled: Boolean

    val offset: Int?
    val limit: Int?
}
