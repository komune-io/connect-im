package io.komune.im.f2.privilege.domain.permission.command

import io.komune.im.commons.model.PermissionIdentifier
import kotlin.js.JsExport
import kotlinx.serialization.Serializable

/**
 * @d2 inherit
 */
@JsExport
@Serializable
data class PermissionDefinedEvent(
    override val identifier: PermissionIdentifier
): PermissionDefinedEventDTO
