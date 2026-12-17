package io.komune.im.f2.user.domain.model

import io.komune.im.commons.model.Address
import io.komune.im.commons.model.UserId
import io.komune.im.f2.organization.domain.model.OrganizationRef
import io.komune.im.f2.privilege.domain.role.model.Role
import kotlin.js.JsExport
import kotlinx.serialization.Serializable

/**
 * @d2 inherit
 */
@JsExport
@Serializable
data class User(
    override val id: UserId,
    override val memberOf: OrganizationRef?,
    override val email: String,
    override val givenName: String,
    override val familyName: String,
    override val address: Address?,
    override val phone: String?,
    override val roles: List<Role>,
    override val attributes: Map<String, String>,
    override val enabled: Boolean,
    override val disabledBy: UserId?,
    override val mfa: List<String>?,
    override val creationDate: Long,
    override val disabledDate: Long?,
): UserDTO
