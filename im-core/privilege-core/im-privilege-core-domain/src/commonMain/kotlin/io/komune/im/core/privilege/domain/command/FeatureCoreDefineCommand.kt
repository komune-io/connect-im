package io.komune.im.core.privilege.domain.command

import io.komune.im.commons.model.FeatureIdentifier
import io.komune.im.core.privilege.domain.model.PrivilegeType
import kotlinx.serialization.Serializable

@Serializable
data class FeatureCoreDefineCommand(
    override val identifier: FeatureIdentifier,
    override val description: String
): PrivilegeCoreDefineCommand {
    override val type = PrivilegeType.FEATURE
}
