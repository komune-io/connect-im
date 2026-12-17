package io.komune.im.f2.organization.domain.model

import io.komune.im.commons.model.OrganizationId
import io.komune.im.commons.model.RoleIdentifier
import kotlin.js.JsExport
import kotlinx.serialization.Serializable

@JsExport
@Serializable
data class OrganizationRef(
    override val id: OrganizationId,
    override val name: String,
    override val roles: List<RoleIdentifier>
): OrganizationRefDTO
