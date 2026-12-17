package io.komune.im.f2.user.client

import f2.client.F2Client
import f2.client.domain.AuthRealm
import f2.client.ktor.F2ClientBuilder
import f2.client.ktor.http.plugin.F2Auth
import f2.dsl.fnc.F2SupplierSingle
import f2.dsl.fnc.f2SupplierSingle
import io.komune.im.f2.user.domain.UserApi
import io.komune.im.f2.user.domain.UserCommandApi
import io.komune.im.f2.user.domain.UserQueryApi
import io.ktor.client.plugins.HttpTimeout

private const val REQUEST_TIMEOUT_MILLIS = 60_000L

fun F2Client.userClient(): F2SupplierSingle<UserClient> = f2SupplierSingle {
    UserClient(this)
}

fun userClient(
    urlBase: String,
    getAuth: suspend () -> AuthRealm,
): F2SupplierSingle<UserClient> = f2SupplierSingle {
    UserClient(
        F2ClientBuilder.get(urlBase) {
            install(HttpTimeout) {
                requestTimeoutMillis = REQUEST_TIMEOUT_MILLIS
            }
            install(F2Auth) {
                this.getAuth = getAuth
            }
        }
    )
}

/** Every user function over F2: the queries of [UserQueryClient] and the commands of [UserCommandClient]. */
open class UserClient(client: F2Client): UserApi,
    UserQueryApi by UserQueryClient(client),
    UserCommandApi by UserCommandClient(client)
