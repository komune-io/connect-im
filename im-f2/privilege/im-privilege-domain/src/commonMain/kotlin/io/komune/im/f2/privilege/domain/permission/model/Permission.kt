package io.komune.im.f2.privilege.domain.permission.model

import io.komune.im.commons.model.FeatureIdentifier
import io.komune.im.commons.model.PermissionId
import io.komune.im.commons.model.PermissionIdentifier
import io.komune.im.core.privilege.domain.model.PrivilegeType
import kotlin.js.JsExport
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.Serializable

/**
 * @d2 inherit
 */
@JsExport
@Serializable
data class Permission(
    override val id: PermissionId,
    override val identifier: PermissionIdentifier,
    override val description: String,
    override val features: List<List<FeatureIdentifier>>?,
    @EncodeDefault(EncodeDefault.Mode.ALWAYS)
    override val type: String = PrivilegeType.PERMISSION.name,
): PermissionDTO
