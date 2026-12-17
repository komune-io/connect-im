package io.komune.im.f2.user.domain.query

import f2.dsl.cqrs.Event
import kotlin.js.JsExport

/**
 * @d2 result
 * @parent [UserExistsByEmailFunction]
 */
@JsExport
interface UserExistsByEmailResultDTO: Event {
    /**
     * True if the user exists, false else.
     * @example true
     */
    val item: Boolean
}
