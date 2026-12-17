package io.komune.im.f2.user.domain.query

import f2.dsl.cqrs.Query
import f2.dsl.fnc.F2Function
import io.komune.im.commons.model.UserId
import kotlin.js.JsExport

/**
 * Get a user by id.
 * @d2 function
 * @parent [io.komune.im.f2.user.domain.D2UserPage]
 * @order 10
 */
typealias UserGetFunction = F2Function<UserGetQuery, UserGetResult>

/**
 * @d2 query
 * @parent [UserGetFunction]
 */
@JsExport
interface UserGetQueryDTO: Query {
    /**
     * Id of the user.
     */
    val id: UserId
}
