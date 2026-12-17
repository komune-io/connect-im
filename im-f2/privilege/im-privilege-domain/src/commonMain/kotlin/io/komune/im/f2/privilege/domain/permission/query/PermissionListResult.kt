package io.komune.im.f2.privilege.domain.permission.query

import io.komune.im.f2.privilege.domain.permission.model.Permission
import kotlin.js.JsExport
import kotlinx.serialization.Serializable

/**
 * @d2 inherit
 */
@JsExport
@Serializable
data class PermissionListResult(
    override val items: List<Permission>
): PermissionListResultDTO
