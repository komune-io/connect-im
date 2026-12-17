package io.komune.im.f2.user.domain.command

import f2.dsl.cqrs.Event
import io.komune.im.commons.model.UserId
import kotlin.js.JsExport

/**
 * @d2 command
 * @parent [UserDisableFunction]
 */
@JsExport
interface UserDisabledEventDTO: Event {
    /**
     * Id of the disabled user.
     */
    val id: UserId
}
