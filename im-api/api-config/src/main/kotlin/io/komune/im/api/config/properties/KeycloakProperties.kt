package io.komune.im.api.config.properties

data class KeycloakProperties(
    val url: String,
    val realm: String,
    val clientId: String,
    val clientSecret: String
) {
    override fun toString() = "KeycloakProperties(url=$url, realm=$realm, clientId=$clientId, clientSecret=***)"
}
