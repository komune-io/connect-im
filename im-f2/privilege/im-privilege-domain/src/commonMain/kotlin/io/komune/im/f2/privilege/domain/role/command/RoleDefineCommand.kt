package io.komune.im.f2.privilege.domain.role.command

import io.komune.im.commons.model.PermissionIdentifier
import io.komune.im.commons.model.RoleIdentifier
import kotlin.js.JsExport
import kotlinx.serialization.Serializable

/**
 * @d2 inherit
 */
@JsExport
@Serializable
data class RoleDefineCommand(
    override val identifier: RoleIdentifier,
    override val description: String,
    override val targets: List<String>,
    override val locale: Map<String, String>,
    override val bindings: Map<String, List<RoleIdentifier>>?,
    override val permissions: List<PermissionIdentifier>?,
): RoleDefineCommandDTO
