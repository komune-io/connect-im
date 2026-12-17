package io.komune.im.f2.privilege.domain.role.command

import f2.dsl.cqrs.Event
import io.komune.im.commons.model.RoleIdentifier
import kotlin.js.JsExport

/**
 * @d2 event
 * @parent [RoleDefineFunction]
 */
@JsExport
interface RoleDefinedEventDTO: Event {
    /**
     * Identifier of the created role.
     */
    val identifier: RoleIdentifier
}
