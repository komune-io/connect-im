package io.komune.im.bdd.core.user.data

import io.komune.im.commons.model.Address
import io.komune.im.commons.model.OrganizationId
import io.komune.im.commons.model.RoleIdentifier
import io.komune.im.commons.model.UserId

/** The fields a user assertion compares. */
data class UserFields(
    val memberOf: OrganizationId?,
    val email: String,
    val givenName: String,
    val familyName: String,
    val address: Address?,
    val phone: String?,
    val roles: List<RoleIdentifier>,
    val attributes: Map<String, String>,
    val isEnabled: Boolean,
    val disabledBy: UserId?,
    val creationDate: Long,
    val disabledDate: Long?,
    val isApiKey: Boolean,
)
