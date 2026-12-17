package io.komune.im.core.user.domain.command

import f2.dsl.cqrs.Event
import io.komune.im.commons.model.UserId
import kotlin.js.JsExport

/**
 * @d2 event
 */
@JsExport
interface UserCoreDeletedEventDTO: Event {
    /**
     * Id of the deleted user.
     */
    val id: UserId
}
