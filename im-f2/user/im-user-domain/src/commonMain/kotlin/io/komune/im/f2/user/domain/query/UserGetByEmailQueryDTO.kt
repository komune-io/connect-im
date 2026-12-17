package io.komune.im.f2.user.domain.query

import f2.dsl.cqrs.Query
import f2.dsl.fnc.F2Function
import kotlin.js.JsExport

/**
 * Get a user by email.
 * @d2 function
 * @parent [io.komune.im.f2.user.domain.D2UserPage]
 * @order 20
 */
typealias UserGetByEmailFunction = F2Function<UserGetByEmailQuery, UserGetByEmailResult>

/**
 * @d2 query
 * @parent [UserGetByEmailFunction]
 */
@JsExport
interface UserGetByEmailQueryDTO: Query {
    /**
     * Email address of the user.
     * @example [io.komune.im.f2.user.domain.model.UserDTO.email]
     */
    val email: String
}
