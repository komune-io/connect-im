package io.komune.im.f2.user.lib

import io.komune.im.commons.model.OrganizationId
import io.komune.im.commons.model.RoleIdentifier
import io.komune.im.commons.model.UserId

/** What [UserFinderService.page] keeps; a null criterion keeps everything. */
data class UserFilter(
    val ids: Collection<UserId>? = null,
    val organizationIds: Collection<OrganizationId>? = null,
    val organizationName: String? = null,
    val name: String? = null,
    val email: String? = null,
    val roles: Collection<RoleIdentifier>? = null,
    val attributes: Map<String, String>? = null,
    val isDisabledIncluded: Boolean = false,
)
