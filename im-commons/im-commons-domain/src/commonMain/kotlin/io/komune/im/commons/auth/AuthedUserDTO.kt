package io.komune.im.commons.auth

import io.komune.im.commons.model.OrganizationId
import io.komune.im.commons.model.UserId
import kotlin.js.JsExport
import kotlin.js.JsName

@JsExport
@JsName("AuthedUserDTO")
interface AuthedUserDTO {
    val id: UserId
    val identifier: String?
    val memberOf: OrganizationId?
    val roles: Array<String>?

    /**
     * Authentication Context Class Reference.
     */
    val acr: String?
}
