package io.komune.im.core.privilege.domain.command

import io.komune.im.commons.model.FeatureIdentifier
import io.komune.im.commons.model.PermissionIdentifier
import io.komune.im.core.privilege.domain.model.PrivilegeType
import kotlinx.serialization.Serializable

@Serializable
data class PermissionCoreDefineCommand(
    override val identifier: PermissionIdentifier,
    override val description: String,
    val features: List<List<FeatureIdentifier>>?
): PrivilegeCoreDefineCommand {
    override val type = PrivilegeType.PERMISSION
}
