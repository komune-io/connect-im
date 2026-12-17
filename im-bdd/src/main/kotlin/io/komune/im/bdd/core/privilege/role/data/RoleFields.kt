package io.komune.im.bdd.core.privilege.role.data

import io.komune.im.commons.model.PermissionIdentifier
import io.komune.im.commons.model.RoleId
import io.komune.im.commons.model.RoleIdentifier
import io.komune.im.core.privilege.domain.model.RoleTarget

/** The fields a role assertion compares. */
data class RoleFields(
    val id: RoleId,
    val identifier: RoleIdentifier,
    val description: String,
    val targets: List<RoleTarget>,
    val locale: Map<String, String>,
    val bindings: Map<RoleTarget, List<RoleIdentifier>>,
    val permissions: List<PermissionIdentifier>,
)
