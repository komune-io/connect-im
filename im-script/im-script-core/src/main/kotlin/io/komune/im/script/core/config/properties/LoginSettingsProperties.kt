package io.komune.im.script.core.config.properties

@Suppress("BooleanPropertyNaming") // wire name: the JSON fields of the space config files
data class LoginSettingsProperties(
    val registrationAllowed: Boolean = false,
    val resetPasswordAllowed : Boolean = true,
    val rememberMe : Boolean = false,
    val registrationEmailAsUsername : Boolean = false
)
