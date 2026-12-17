package io.komune.im.commons.auth

import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken

class TokenInfo(private val authentication: JwtAuthenticationToken?) {

    fun getEmail(): String? = authentication?.token?.getClaimAsString("email")

    fun getClientId(): String? = authentication?.token?.getClaimAsString("clientId")

    fun getUsername(): String? = authentication?.token?.getClaimAsString(PREFERRED_USERNAME_CLAIM_NAME)

    fun getGivenName(): String? = authentication?.token?.getClaimAsString(PREFERRED_USERNAME_CLAIM_NAME)

    fun getFamilyName(): String? = authentication?.token?.getClaimAsString(PREFERRED_USERNAME_CLAIM_NAME)

    fun getName(): String? = authentication?.token?.getClaimAsString(PREFERRED_USERNAME_CLAIM_NAME)

    fun getOrganizationId(): String? = authentication?.token?.getClaimAsString("memberOf")

    fun getUserId(): String? = authentication?.token?.getClaimAsString(PREFERRED_USERNAME_CLAIM_NAME)

    fun getAcr(): String? = authentication?.token?.getClaimAsString("acr")

    fun getRoles() = authentication
        ?.authorities
        ?.mapNotNull { granted -> granted.authority?.removePrefix(ROLE_PREFIX) }
        .orEmpty()
        .toTypedArray()

}
