package io.komune.im.f2.user.domain.command

import f2.dsl.cqrs.Event
import io.komune.im.commons.model.UserId
import kotlin.js.JsExport

/**
 * @d2 event
 * @parent [UserCreateFunction]
 */
@JsExport
interface UserCreatedEventDTO: Event {
    /**
     * Id of the created user.
     */
    val id: UserId
}
