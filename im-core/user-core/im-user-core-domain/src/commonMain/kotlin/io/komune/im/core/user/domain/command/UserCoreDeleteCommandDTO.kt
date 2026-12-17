package io.komune.im.core.user.domain.command

import f2.dsl.cqrs.Command
import io.komune.im.commons.model.UserId
import kotlin.js.JsExport

/**
 * @d2 command
 */
@JsExport
interface UserCoreDeleteCommandDTO: Command {
    /**
     * Id of the user to delete.
     */
    val id: UserId
}
