package io.komune.im.f2.privilege.domain.role.command

import io.komune.im.commons.model.RoleIdentifier
import kotlin.js.JsExport
import kotlinx.serialization.Serializable

/**
 * @d2 inherit
 */
@JsExport
@Serializable
data class RoleDefinedEvent(
    override val identifier: RoleIdentifier
): RoleDefinedEventDTO
