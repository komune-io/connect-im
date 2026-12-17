package io.komune.im.f2.privilege.domain.permission.command

import f2.dsl.cqrs.Event
import io.komune.im.commons.model.PermissionIdentifier
import kotlin.js.JsExport

/**
 * @d2 event
 * @parent [PermissionDefineFunction]
 */
@JsExport
interface PermissionDefinedEventDTO: Event {
    /**
     * Identifier of the created permission.
     */
    val identifier: PermissionIdentifier
}
