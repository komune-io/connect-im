package io.komune.im.api.config.properties

data class UserProperties(
    @Suppress("BooleanPropertyNaming") // wire name: the connect.im.user.email-as-username config key
    val emailAsUsername: Boolean = false,
    val defaultRoleIdentifiers: String = "",
    val welcomeLinkLifespanSeconds: Int = DEFAULT_WELCOME_LINK_LIFESPAN_SECONDS,
) {
    companion object {
        const val DEFAULT_WELCOME_LINK_LIFESPAN_SECONDS = 7 * 24 * 60 * 60
    }
}
