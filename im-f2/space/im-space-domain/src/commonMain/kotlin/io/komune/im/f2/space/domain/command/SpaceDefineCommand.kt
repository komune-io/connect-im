package io.komune.im.f2.space.domain.command

import kotlin.js.JsExport
import kotlinx.serialization.Serializable

/**
 * @d2 inherit
 */
@JsExport
@Serializable
data class SpaceDefineCommand(
    override val identifier: String,
    override val displayName: String?,
    override val theme: String?,
    override val smtp: Map<String, String>?,
    override val locales: List<String>?,
    override val settings: SpaceSettings?,
    override val mfa: List<String>?,
    override val sslRequired: String? = null,
): SpaceDefineCommandDTO
