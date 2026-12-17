package io.komune.im.f2.privilege.domain.permission.query

import io.komune.im.commons.model.PermissionIdentifier
import kotlin.js.JsExport
import kotlinx.serialization.Serializable

@JsExport
@Serializable
data class PermissionGetQuery(
    override val identifier: PermissionIdentifier
): PermissionGetQueryDTO
