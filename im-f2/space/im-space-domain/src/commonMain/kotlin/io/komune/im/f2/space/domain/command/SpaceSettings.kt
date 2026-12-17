package io.komune.im.f2.space.domain.command

import kotlin.js.JsExport
import kotlinx.serialization.Serializable

/**
 * @d2 inherit
 */
@JsExport
@Serializable
data class SpaceSettings(
    override val registrationAllowed: Boolean?,
    override val rememberMe: Boolean?,
    override val resetPasswordAllowed: Boolean?,
    override val registrationEmailAsUsername: Boolean?
): SpaceSettingsDTO
