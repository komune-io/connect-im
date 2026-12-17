package io.komune.im.core.mfa.domain.model

enum class AuthenticationProvider(val id: String) {
    FORM_FLOW("registration-page-form"),
    USERNAME_PASSWORD("auth-username-password-form"),
    COOKIE("auth-cookie"),
    RESET_PASSWORD("reset-password"),
    RESET_CREDENTIALS_CHOOSE_USER("reset-credentials-choose-user"),
    RESET_CREDENTIALS_EMAIL("reset-credential-email"),
    OTP_FORM("auth-otp-form"),
    ALLOW_ACCESS("allow-access-authenticator"),
    IDP_REDIRECT("identity-provider-redirector"),
    CONDITIONAL_USER_ATTRIBUTE("conditional-user-attribute"),
    CONDITIONAL_USER_ROLE("conditional-user-role"),
    CONDITIONAL_USER_CONFIGURED("conditional-user-configured"),
    CONDITIONAL_LEVEL_OF_AUTHENTICATION("conditional-level-of-authentication"),
    CONDITIONAL_SUB_FLOW_EXECUTED("conditional-sub-flow-executed"),
    KERBEROS("auth-kerberos");

    override fun toString(): String = id
}
