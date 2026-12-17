package io.komune.im.f2.user.domain.command

import f2.dsl.cqrs.Event
import io.komune.im.commons.model.UserId
import kotlin.js.JsExport
import kotlin.js.JsName

/**
 * @d2 event
 * @parent [UserUpdatePasswordFunction]
 */
@JsExport
@JsName("UserUpdatedPasswordEventDTO")
interface UserUpdatedPasswordEventDTO: Event {
    /**
     * Identifier of the updated user.
     */
    val id: UserId
}
