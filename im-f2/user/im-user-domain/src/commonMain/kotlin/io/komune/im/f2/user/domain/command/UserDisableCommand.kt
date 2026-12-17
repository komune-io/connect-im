package io.komune.im.f2.user.domain.command

import io.komune.im.commons.model.UserId
import kotlin.js.JsExport
import kotlinx.serialization.Serializable

/**
 * @d2 inherit
 */
@JsExport
@Serializable
data class UserDisableCommand(
    override val id: UserId,
    override val disabledBy: UserId?,
    override val anonymize: Boolean,
    override val attributes: Map<String, String>?
): UserDisableCommandDTO
