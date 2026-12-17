package io.komune.im.apikey.lib

import io.komune.im.commons.model.OrganizationId

/** What [ApiKeyFinderService.page] keeps; a null criterion keeps everything. */
data class ApiKeyFilter(
    val search: String? = null,
    val organizationId: OrganizationId? = null,
    val role: String? = null,
    val attributes: Map<String, String>? = null,
    val isDisabledIncluded: Boolean = false,
)
