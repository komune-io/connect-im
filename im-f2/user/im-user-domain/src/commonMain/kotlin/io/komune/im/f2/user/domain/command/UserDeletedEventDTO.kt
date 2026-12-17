package io.komune.im.f2.user.domain.command

import io.komune.im.core.user.domain.command.UserCoreDeletedEventDTO
import kotlin.js.JsExport

/**
 * Event sent when a user has been deleted.
 */
@JsExport
interface UserDeletedEventDTO: UserCoreDeletedEventDTO
