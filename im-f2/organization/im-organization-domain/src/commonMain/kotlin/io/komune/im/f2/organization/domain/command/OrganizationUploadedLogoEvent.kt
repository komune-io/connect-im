package io.komune.im.f2.organization.domain.command

import io.komune.im.commons.model.OrganizationId
import kotlinx.serialization.Serializable

/**
 * @d2 event
 * @parent [OrganizationUploadLogoFunction]
 */
@Serializable
data class OrganizationUploadedLogoEvent(
    /**
     * Identifier of the organization.
     */
    override val id: OrganizationId,

    /**
     * Public URL of the newly uploaded logo.
     */
    override val url: String
): OrganizationUploadedLogoEventDTO
