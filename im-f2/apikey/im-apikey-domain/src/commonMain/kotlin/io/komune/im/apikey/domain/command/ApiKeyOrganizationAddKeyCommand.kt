package io.komune.im.apikey.domain.command

import io.komune.im.commons.model.OrganizationId
import io.komune.im.commons.model.RoleIdentifier
import kotlin.js.JsExport
import kotlinx.serialization.Serializable

/**
 * @d2 inherit
 */
@JsExport
@Serializable
data class ApiKeyOrganizationAddKeyCommand(
    override val organizationId: OrganizationId,
    override val name: String,
    override val secret: String? = null,
    override val roles: List<RoleIdentifier>
): ApiKeyOrganizationAddCommandDTO
