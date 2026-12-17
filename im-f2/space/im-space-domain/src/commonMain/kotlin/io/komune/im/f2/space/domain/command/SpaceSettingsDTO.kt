package io.komune.im.f2.space.domain.command

import kotlin.js.JsExport

/**
 * @d2 inherit
 */
@JsExport
interface SpaceSettingsDTO {
    val registrationAllowed: Boolean?
    val rememberMe: Boolean?
    val resetPasswordAllowed: Boolean?
    val registrationEmailAsUsername: Boolean?
}
