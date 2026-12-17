package io.komune.im.core.organization.api

import io.komune.im.commons.model.OrganizationId
import io.komune.im.commons.model.RoleIdentifier

/** What [OrganizationCoreFinderService.page] keeps; a null criterion keeps everything. */
data class OrganizationCoreFilter(
    val ids: Collection<OrganizationId>? = null,
    val identifier: String? = null,
    val name: String? = null,
    val roles: Collection<RoleIdentifier>? = null,
    val attributes: Map<String, (String?) -> Boolean>? = null,
    val isDisabledIncluded: Boolean = false,
)
