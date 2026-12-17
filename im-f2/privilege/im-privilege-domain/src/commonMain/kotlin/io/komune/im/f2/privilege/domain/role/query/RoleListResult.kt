package io.komune.im.f2.privilege.domain.role.query

import io.komune.im.f2.privilege.domain.role.model.Role
import kotlin.js.JsExport
import kotlinx.serialization.Serializable

/**
 * @d2 inherit
 */
@JsExport
@Serializable
data class RoleListResult(
    override val items: List<Role>
): RoleListResultDTO
