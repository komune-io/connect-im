package io.komune.im.f2.user.domain.command

import io.komune.im.commons.model.Address
import io.komune.im.commons.model.OrganizationId
import io.komune.im.commons.model.RoleIdentifier
import io.komune.im.commons.model.UserId
import kotlin.js.JsExport
import kotlinx.serialization.Serializable

/**
 * @d2 inherit
 */
@JsExport
@Serializable
data class UserUpdateCommand(
    override val id: UserId,
    override val givenName: String,
    override val familyName: String,
    override val address: Address?,
    override val phone: String?,
    override val roles: List<RoleIdentifier>,
    override val memberOf: OrganizationId?,
    override val attributes: Map<String, String>?,
): UserUpdateCommandDTO
