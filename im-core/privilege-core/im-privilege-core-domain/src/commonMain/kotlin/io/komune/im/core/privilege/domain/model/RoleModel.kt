package io.komune.im.core.privilege.domain.model

import io.komune.im.commons.model.PermissionIdentifier
import io.komune.im.commons.model.RoleId
import io.komune.im.commons.model.RoleIdentifier
import kotlinx.serialization.Serializable

@Serializable
data class RoleModel(
    override val id: RoleId,
    override val identifier: RoleIdentifier,
    override val description: String,
    val targets: List<RoleTarget>,
    val locale: Map<String, String>,
    val bindings: Map<RoleTarget, List<RoleIdentifier>>,
    val permissions: List<PermissionIdentifier>,
): Privilege {
    override val type = PrivilegeType.ROLE
}
