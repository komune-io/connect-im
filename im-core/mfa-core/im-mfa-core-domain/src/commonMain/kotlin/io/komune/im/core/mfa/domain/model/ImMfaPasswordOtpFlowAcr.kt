package io.komune.im.core.mfa.domain.model

import kotlin.js.JsExport

@JsExport
enum class ImMfaPasswordOtpFlowAcr(val key: String, val level: Int) {
    PASSWORD_ONLY(key = "password-only", level = 1),
    PASSWORD_OTP(key = "password-otp", level = 2);

    companion object {
        fun asKeycloakMap() = entries.map { it.key to it.level.toString() }.toMap()
    }
}
