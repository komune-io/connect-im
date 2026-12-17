package io.komune.im.apikey.domain.model

import io.komune.im.commons.model.ClientId
import io.komune.im.commons.model.ClientIdentifier
import io.komune.im.f2.privilege.domain.role.model.Role
import kotlin.js.JsExport
import kotlinx.serialization.Serializable

typealias ApiKeyId = ClientId

typealias ApiKeyIdentifier = ClientIdentifier

@JsExport
@Serializable
data class ApiKey(
    override val id: ApiKeyId,
    override val name: String,
    override val identifier: ApiKeyIdentifier,
    override val roles: List<Role>,
    override val creationDate: Long
): ApiKeyDTO
