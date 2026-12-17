package io.komune.im.f2.user.domain.command

import f2.dsl.cqrs.Event
import io.komune.im.commons.model.UserId
import kotlin.js.JsExport

/**
 * @d2 event
 * @parent [UserUpdateEmailFunction]
 */
@JsExport
interface UserUpdatedEmailEventDTO: Event {
    /**
     * Id of the user.
     */
    val id: UserId
}
