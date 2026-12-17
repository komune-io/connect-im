package io.komune.im.f2.privilege.domain.permission.command

import io.komune.im.commons.model.FeatureIdentifier
import io.komune.im.commons.model.PermissionIdentifier
import kotlin.js.JsExport
import kotlinx.serialization.Serializable

/**
 * @d2 inherit
 */
@JsExport
@Serializable
data class PermissionDefineCommand(
    override val identifier: PermissionIdentifier,
    override val description: String,
    override val features: List<List<FeatureIdentifier>>?
): PermissionDefineCommandDTO
