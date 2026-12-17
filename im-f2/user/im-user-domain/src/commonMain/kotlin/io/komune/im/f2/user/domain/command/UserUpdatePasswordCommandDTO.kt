package io.komune.im.f2.user.domain.command

import f2.dsl.cqrs.Command
import f2.dsl.fnc.F2Function
import io.komune.im.commons.model.UserId
import kotlin.js.JsExport
import kotlin.js.JsName

/**
 * Set a new password for a user.
 * @d2 function
 * @parent [io.komune.im.f2.user.domain.D2UserPage]
 * @order 40
 */
typealias UserUpdatePasswordFunction = F2Function<UserUpdatePasswordCommand, UserUpdatedPasswordEvent>

/**
 * @d2 command
 * @parent [UserUpdatePasswordFunction]
 */
@JsExport
@JsName("UserUpdatePasswordCommandDTO")
interface UserUpdatePasswordCommandDTO: Command {
    /**
     * Identifier of the user.
     */
    val id: UserId

    /**
     * New password of the user.
     * @example "vErY_sEcUre_n3wP455W0RD"
     */
    val password: String
}
