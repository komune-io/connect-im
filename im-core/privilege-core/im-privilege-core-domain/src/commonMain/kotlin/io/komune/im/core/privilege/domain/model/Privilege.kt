package io.komune.im.core.privilege.domain.model

import io.komune.im.commons.model.PrivilegeId
import io.komune.im.commons.model.PrivilegeIdentifier
import kotlinx.serialization.Serializable

@Serializable
sealed interface Privilege {
    val id: PrivilegeId
    val identifier: PrivilegeIdentifier
    val description: String
    val type: PrivilegeType
}
