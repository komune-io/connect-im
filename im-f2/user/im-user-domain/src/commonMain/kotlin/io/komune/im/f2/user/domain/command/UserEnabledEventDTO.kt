package io.komune.im.f2.user.domain.command

import f2.dsl.cqrs.Event
import io.komune.im.commons.model.UserId
import kotlin.js.JsExport
import kotlin.js.JsName

/**
 * @d2 event
 * @parent [io.komune.im.f2.user.domain.D2UserF2Page]
 */
@JsExport
@JsName("UserEnabledEventDTO")
interface UserEnabledEventDTO : Event {
    /**
     * User id enabled.
     */
    val id: UserId
}
