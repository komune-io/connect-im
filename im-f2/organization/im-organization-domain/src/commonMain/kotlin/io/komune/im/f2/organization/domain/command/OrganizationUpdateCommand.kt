package io.komune.im.f2.organization.domain.command

import io.komune.im.commons.model.Address
import io.komune.im.commons.model.OrganizationId
import kotlin.js.JsExport
import kotlinx.serialization.Serializable

@JsExport
@Serializable
data class OrganizationUpdateCommand(
    override val id: OrganizationId,
    override val name: String,
    override val description: String?,
    override val address: Address?,
    override val website: String?,
    override val roles: List<String>?,
    override val attributes: Map<String, String>?,
    override val status: String?
): OrganizationUpdateCommandDTO
