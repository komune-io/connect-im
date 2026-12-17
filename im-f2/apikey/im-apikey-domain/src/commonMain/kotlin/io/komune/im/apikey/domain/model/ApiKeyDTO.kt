package io.komune.im.apikey.domain.model

import io.komune.im.f2.privilege.domain.role.model.RoleDTO
import kotlin.js.JsExport
import kotlin.js.JsName

@JsExport
@JsName("ApiKeyDTO")
interface ApiKeyDTO {
    val id: ApiKeyId
    val name: String
    val identifier: ApiKeyIdentifier
    val roles: List<RoleDTO>
    val creationDate: Long
}
