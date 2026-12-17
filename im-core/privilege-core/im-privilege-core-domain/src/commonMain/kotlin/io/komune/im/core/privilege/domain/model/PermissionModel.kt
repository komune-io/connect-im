package io.komune.im.core.privilege.domain.model

import io.komune.im.commons.model.FeatureIdentifier
import io.komune.im.commons.model.PermissionId
import io.komune.im.commons.model.PermissionIdentifier
import kotlinx.serialization.Serializable

@Serializable
data class PermissionModel(
    override val id: PermissionId,
    override val identifier: PermissionIdentifier,
    override val description: String,
    val features: List<List<FeatureIdentifier>>?
): Privilege {
    override val type = PrivilegeType.PERMISSION
}
