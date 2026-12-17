package io.komune.im.f2.privilege.domain.role.query

import io.komune.im.commons.model.RoleIdentifier
import kotlin.js.JsExport
import kotlinx.serialization.Serializable

/**
 * @d2 inherit
 */
@JsExport
@Serializable
data class RoleGetQuery(
    override val identifier: RoleIdentifier
): RoleGetQueryDTO
