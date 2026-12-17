package io.komune.im.core.privilege.domain.model

import io.komune.im.commons.model.FeatureId
import io.komune.im.commons.model.FeatureIdentifier
import kotlinx.serialization.Serializable

@Serializable
data class FeatureModel(
    override val id: FeatureId,
    override val identifier: FeatureIdentifier,
    override val description: String
): Privilege {
    override val type = PrivilegeType.FEATURE
}
