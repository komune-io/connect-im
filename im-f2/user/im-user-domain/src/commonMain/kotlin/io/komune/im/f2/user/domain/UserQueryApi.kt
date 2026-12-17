package io.komune.im.f2.user.domain

import io.komune.im.f2.user.domain.query.UserExistsByEmailFunction
import io.komune.im.f2.user.domain.query.UserGetByEmailFunction
import io.komune.im.f2.user.domain.query.UserGetFunction
import io.komune.im.f2.user.domain.query.UserPageFunction

interface UserQueryApi {
    /** Fetch a User by its ID. */
    fun userGet(): UserGetFunction
    /** Fetch a User by its email address. */
    fun userGetByEmail(): UserGetByEmailFunction
    /** Check if a User exists by its email address. */
    fun userExistsByEmail(): UserExistsByEmailFunction
    /** Fetch a page of users. */
    fun userPage(): UserPageFunction

}
