package io.komune.im.core.privilege.domain.command

import io.komune.im.commons.model.PrivilegeIdentifier
import io.komune.im.core.privilege.domain.model.PrivilegeType
import kotlinx.serialization.Serializable

@Serializable
sealed interface PrivilegeCoreDefineCommand {
    val identifier: PrivilegeIdentifier
    val description: String
    val type: PrivilegeType
}
