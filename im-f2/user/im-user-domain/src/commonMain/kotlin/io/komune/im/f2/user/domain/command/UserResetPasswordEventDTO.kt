package io.komune.im.f2.user.domain.command

import f2.dsl.cqrs.Event
import io.komune.im.commons.model.UserId
import kotlin.js.JsExport
import kotlin.js.JsName

/**
 * @d2 event
 * @parent [UserResetPasswordFunction]
 */
@JsExport
@JsName("UserResetPasswordEventDTO")
interface UserResetPasswordEventDTO: Event {
    /**
     * Id of the user that received the email.
     */
    val id: UserId
}
