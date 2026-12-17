package io.komune.im.core.user.domain.command

import io.komune.im.commons.model.UserId
import kotlin.js.JsExport
import kotlinx.serialization.Serializable

@JsExport
@Serializable
data class UserCoreDeletedEvent(
    override val id: UserId
): UserCoreDeletedEventDTO
