package io.komune.im.core.privilege.domain.command

import io.komune.im.commons.model.PermissionIdentifier
import io.komune.im.commons.model.RoleIdentifier
import io.komune.im.core.privilege.domain.model.PrivilegeType
import io.komune.im.core.privilege.domain.model.RoleTarget
import kotlinx.serialization.Serializable

@Serializable
data class RoleCoreDefineCommand(
    override val identifier: RoleIdentifier,
    override val description: String,
    val targets: List<RoleTarget>,
    val locale: Map<String, String>,
    val bindings: Map<RoleTarget, List<RoleIdentifier>>?,
    val permissions: List<PermissionIdentifier>?,
): PrivilegeCoreDefineCommand {
    override val type = PrivilegeType.ROLE
}
