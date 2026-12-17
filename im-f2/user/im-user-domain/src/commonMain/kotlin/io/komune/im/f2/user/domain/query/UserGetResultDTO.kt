package io.komune.im.f2.user.domain.query

import f2.dsl.cqrs.Event
import io.komune.im.f2.user.domain.model.UserDTO
import kotlin.js.JsExport

/**
 * @d2 result
 * @parent [UserGetFunction]
 */
@JsExport
interface UserGetResultDTO: Event {
    /**
     * The user matching the given id, or null if not does not exist.
     */
    val item: UserDTO?
}
