package io.komune.im.keycloak.plugin.client

/** The action token to ask for: who, in which realm, for which client and action. */
data class ActionTokenRequest(
    val realm: String,
    val clientId: String,
    val action: String,
    val userId: String,
    val redirectUri: String? = null,
)
