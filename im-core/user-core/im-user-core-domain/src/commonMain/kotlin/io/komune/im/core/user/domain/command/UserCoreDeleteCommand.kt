package io.komune.im.core.user.domain.command

import io.komune.im.commons.model.UserId
import kotlin.js.JsExport
import kotlinx.serialization.Serializable

/**
 * @d2 inherit
 */
@JsExport
@Serializable
data class UserCoreDeleteCommand(
    override val id: UserId
): UserCoreDeleteCommandDTO
