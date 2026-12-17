package io.komune.im.f2.user.domain.query

import f2.dsl.cqrs.Query
import f2.dsl.fnc.F2Function
import kotlin.js.JsExport

/**
 * Check if a user exists by email.
 * @d2 function
 * @parent [io.komune.im.f2.user.domain.D2UserPage]
 * @order 21
 */
typealias UserExistsByEmailFunction = F2Function<UserExistsByEmailQuery, UserExistsByEmailResult>

/**
 * @d2 query
 * @parent [UserExistsByEmailFunction]
 */
@JsExport
interface UserExistsByEmailQueryDTO: Query {
    /**
     * Email address of the user.
     * @example [io.komune.im.f2.user.domain.model.UserDTO.email]
     */
    val email: String
}
