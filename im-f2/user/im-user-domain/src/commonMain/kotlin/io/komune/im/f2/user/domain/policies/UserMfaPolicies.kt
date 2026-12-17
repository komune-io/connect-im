package io.komune.im.f2.user.domain.policies

import io.komune.im.commons.auth.AuthedUserDTO
import io.komune.im.commons.auth.ImPermission
import io.komune.im.commons.auth.hasAcr
import io.komune.im.commons.auth.hasRole
import io.komune.im.core.mfa.domain.model.ImMfaPasswordOtpFlowAcr
import io.komune.im.f2.user.domain.model.UserDTO
import kotlin.js.JsExport
import kotlin.js.JsName

/**
 * Multifactor authentication rights on a user.
 */
@JsExport
@JsName("UserMfaPolicies")
object UserMfaPolicies {
    /**
     * User can configure mfa.
     */
    fun canConfigureMfa(authedUser: AuthedUserDTO, user: UserDTO): Boolean = isMySelfWithMyUserRole(authedUser, user)

    /**
     * User can disable mfa.
     */
    fun canDisableMfa(authedUser: AuthedUserDTO, user: UserDTO): Boolean =
        isMySelfWithMyUserRole(authedUser, user) && !authedUser.hasRole(ImPermission.IM_FORCE_MFA_OTP)

    /**
     * User can disable mfa.
     */
    fun canDisableMfaAcr(authedUser: AuthedUserDTO): Boolean =
        authedUser.hasAcr(ImMfaPasswordOtpFlowAcr.PASSWORD_OTP.key)
}
