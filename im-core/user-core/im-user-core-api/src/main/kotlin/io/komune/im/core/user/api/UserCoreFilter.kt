package io.komune.im.core.user.api

import io.komune.im.commons.model.OrganizationId
import io.komune.im.commons.model.RoleIdentifier
import io.komune.im.commons.model.UserId

/** What [UserCoreFinderService.page] keeps; a null criterion keeps everything. */
data class UserCoreFilter(
    val ids: Collection<UserId>? = null,
    val organizationIds: Collection<OrganizationId>? = null,
    val name: String? = null,
    val email: String? = null,
    val roles: Collection<RoleIdentifier>? = null,
    val attributes: Map<String, String>? = null,
    val isDisabledIncluded: Boolean = false,
)
