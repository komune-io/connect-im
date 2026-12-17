package io.komune.im.f2.privilege.domain.role.query

import kotlin.js.JsExport
import kotlinx.serialization.Serializable

/**
 * @d2 inherit
 */
@JsExport
@Serializable
data class RoleListQuery(
    override val target: String?
): RoleListQueryDTO
