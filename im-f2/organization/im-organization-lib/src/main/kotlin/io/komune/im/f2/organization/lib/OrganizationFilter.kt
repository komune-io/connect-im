package io.komune.im.f2.organization.lib

import io.komune.im.commons.model.RoleIdentifier
import io.komune.im.f2.organization.domain.model.OrganizationStatus

/** What [OrganizationFinderService.page] keeps; a null criterion keeps everything. */
data class OrganizationFilter(
    val name: String? = null,
    val roles: Collection<RoleIdentifier>? = null,
    val attributes: Map<String, String>? = null,
    val status: Collection<OrganizationStatus>? = null,
    val isDisabledIncluded: Boolean = false,
)
