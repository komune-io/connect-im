package io.komune.im.f2.user.domain.command

import f2.dsl.cqrs.Command
import f2.dsl.fnc.F2Function
import io.komune.im.commons.model.UserId
import kotlin.js.JsExport
import kotlin.js.JsName

/**
 * Send an email to a user for them to reset their password.
 * @d2 function
 * @parent [io.komune.im.f2.user.domain.D2UserPage]
 * @order 50
 */
typealias UserResetPasswordFunction = F2Function<UserResetPasswordCommand, UserResetPasswordEvent>

/**
 * @d2 command
 * @parent [UserResetPasswordFunction]
 */
@JsExport
@JsName("UserResetPasswordCommandDTO")
interface UserResetPasswordCommandDTO: Command {
    /**
     * Id of the user to reset the password for.
     */
    val id: UserId
}
