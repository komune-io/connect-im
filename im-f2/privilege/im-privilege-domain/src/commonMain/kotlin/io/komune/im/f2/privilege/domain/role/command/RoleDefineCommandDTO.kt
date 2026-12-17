package io.komune.im.f2.privilege.domain.role.command

import f2.dsl.fnc.F2Function
import io.komune.im.commons.model.PermissionIdentifier
import io.komune.im.commons.model.RoleIdentifier
import kotlin.js.JsExport

/**
 * Create or update a role.
 * @d2 function
 * @parent [io.komune.im.f2.privilege.domain.D2RolePage]
 * @order 10
 */
typealias RoleDefineFunction = F2Function<RoleDefineCommand, RoleDefinedEvent>

/**
 * @d2 command
 * @parent [RoleDefineFunction]
 */
@JsExport
interface RoleDefineCommandDTO {
    /**
     * @ref [io.komune.im.f2.privilege.domain.role.model.Role.identifier]
     */
    val identifier: RoleIdentifier

    /**
     * @ref [io.komune.im.f2.privilege.domain.role.model.Role.description]
     */
    val description: String

    /**
     * @ref [io.komune.im.f2.privilege.domain.role.model.Role.targets]
     */
    val targets: List<String>

    /**
     * @ref [io.komune.im.f2.privilege.domain.role.model.Role.locale]
     */
    val locale: Map<String, String>

    /**
     * @ref [io.komune.im.f2.privilege.domain.role.model.Role.bindings]
     */
    val bindings: Map<String, List<RoleIdentifier>>?

    /**
     * @ref [io.komune.im.f2.privilege.domain.role.model.Role.permissions]
     */
    val permissions: List<PermissionIdentifier>?
}
