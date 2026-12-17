package io.komune.im.core.privilege.domain.command

import f2.dsl.cqrs.Event
import io.komune.im.commons.model.PrivilegeIdentifier
import io.komune.im.core.privilege.domain.model.PrivilegeType
import kotlinx.serialization.Serializable

@Serializable
data class PrivilegeCoreDefinedEvent(
    val identifier: PrivilegeIdentifier,
    val type: PrivilegeType
): Event
