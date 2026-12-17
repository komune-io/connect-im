package io.komune.im.f2.user.domain.query

import f2.dsl.cqrs.Event
import io.komune.im.f2.user.domain.model.UserDTO
import kotlin.js.JsExport

/**
 * @d2 result
 * @parent [UserGetByEmailFunction]
 */
@JsExport
interface UserGetByEmailResultDTO: Event {
    /**
     * The user matching the email, or null if it does not exist.
     */
    val item: UserDTO?
}
