package io.komune.im.f2.user.client

import f2.client.F2Client
import f2.client.function
import io.komune.im.f2.user.domain.UserQueryApi
import io.komune.im.f2.user.domain.query.UserExistsByEmailFunction
import io.komune.im.f2.user.domain.query.UserExistsByEmailQuery
import io.komune.im.f2.user.domain.query.UserExistsByEmailResult
import io.komune.im.f2.user.domain.query.UserGetByEmailFunction
import io.komune.im.f2.user.domain.query.UserGetByEmailQuery
import io.komune.im.f2.user.domain.query.UserGetByEmailResult
import io.komune.im.f2.user.domain.query.UserGetFunction
import io.komune.im.f2.user.domain.query.UserGetQuery
import io.komune.im.f2.user.domain.query.UserGetResult
import io.komune.im.f2.user.domain.query.UserPageFunction
import io.komune.im.f2.user.domain.query.UserPageQuery
import io.komune.im.f2.user.domain.query.UserPageResult

/** The user queries over F2. */
open class UserQueryClient(private val client: F2Client): UserQueryApi {
    override fun userGet(): UserGetFunction = client.function<UserGetQuery, UserGetResult>(this::userGet.name)
    override fun userGetByEmail(): UserGetByEmailFunction =
        client.function<UserGetByEmailQuery, UserGetByEmailResult>(this::userGetByEmail.name)
    override fun userExistsByEmail(): UserExistsByEmailFunction =
        client.function<UserExistsByEmailQuery, UserExistsByEmailResult>(this::userExistsByEmail.name)
    override fun userPage(): UserPageFunction = client.function<UserPageQuery, UserPageResult>(this::userPage.name)
}
