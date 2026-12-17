package io.komune.im.f2.organization.domain.model

import io.komune.im.commons.model.Address
import io.komune.im.commons.model.OrganizationId
import io.komune.im.f2.privilege.domain.role.model.Role
import kotlin.js.JsExport
import kotlinx.serialization.Serializable

/**
 * @d2 inherit
 */
@JsExport
@Serializable
data class Organization(
    override val id: OrganizationId,
    override val siret: String?,
    override val name: String,
    override val description: String?,
    override val address: Address?,
    override val website: String?,
    override val attributes: Map<String, String>,
    override val roles: List<Role>,
    override val logo: String?,
    override val status: String,
    override val enabled: Boolean,
    override val disabledBy: OrganizationId?,
    override val creationDate: Long,
    override val disabledDate: Long?
): OrganizationDTO
