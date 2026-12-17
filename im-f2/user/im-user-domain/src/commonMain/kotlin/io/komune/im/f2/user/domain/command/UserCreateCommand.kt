package io.komune.im.f2.user.domain.command

import io.komune.im.commons.model.Address
import io.komune.im.commons.model.OrganizationId
import io.komune.im.commons.model.RoleIdentifier
import kotlin.js.JsExport
import kotlinx.serialization.Serializable

/**
 * @d2 inherit
 */
@JsExport
@Serializable
data class UserCreateCommand(
    override val email: String,
    override val password: String? = null,
    override val givenName: String,
    override val familyName: String,
    override val address: Address? = null,
    override val phone: String? = null,
    override val roles: List<RoleIdentifier>,
    override val memberOf: OrganizationId? = null,
    override val attributes: Map<String, String>? = null,
    override val isEmailVerified: Boolean = false,
    override val isPasswordTemporary: Boolean = false,
    override val sendResetPassword: Boolean = false,
    override val sendVerifyEmail: Boolean = true
): UserCreateCommandDTO
