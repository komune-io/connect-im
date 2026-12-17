package io.komune.im.f2.organization.domain.command

import io.komune.im.commons.model.Address
import io.komune.im.commons.model.OrganizationId
import io.komune.im.f2.organization.domain.model.OrganizationStatusValues
import kotlin.js.JsExport
import kotlinx.serialization.Serializable

@JsExport
@Serializable
data class OrganizationCreateCommand(
    override val siret: String? = null,
    override val name: String,
    override val description: String? = null,
    override val address: Address? = null,
    override val website: String? = null,
    override val roles: List<String>? = null,
    override val parentOrganizationId: OrganizationId? = null,
    override val attributes: Map<String, String>? = null,
    override val status: String = OrganizationStatusValues.pending()
): OrganizationCreateCommandDTO
