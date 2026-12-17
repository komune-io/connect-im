package io.komune.im.f2.organization.domain.command

import io.komune.im.commons.model.OrganizationId
import kotlinx.serialization.Serializable

/**
 * @d2 command
 * @parent [OrganizationUploadLogoFunction]
 */
@Serializable
data class OrganizationUploadLogoCommand(
    /**
     * Identifier of the organization.
     */
    override val id: OrganizationId
): OrganizationUploadLogoCommandDTO
