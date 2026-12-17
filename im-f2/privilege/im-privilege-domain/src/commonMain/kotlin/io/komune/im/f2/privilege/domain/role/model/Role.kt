package io.komune.im.f2.privilege.domain.role.model

import io.komune.im.commons.model.PermissionIdentifier
import io.komune.im.commons.model.RoleId
import io.komune.im.commons.model.RoleIdentifier
import io.komune.im.core.privilege.domain.model.PrivilegeType
import kotlin.js.JsExport
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.Serializable

/**
 * @d2 inherit
 */
@JsExport
@Serializable
data class Role(
    override val id: RoleId,
    override val identifier: RoleIdentifier,
    override val description: String,
    override val targets: List<String>,
    override val locale: Map<String, String>,
    override val bindings: Map<String, List<Role>>,
    override val permissions: List<PermissionIdentifier>,
    @EncodeDefault(EncodeDefault.Mode.ALWAYS)
    override val type: String = PrivilegeType.ROLE.name,
): RoleDTO
