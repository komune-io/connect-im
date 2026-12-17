package io.komune.im.script.space.config.config

import io.komune.im.commons.model.Address
import io.komune.im.commons.model.RoleIdentifier

data class OrganizationData(
    val siret: String? = null,
    val name: String,
    val description: String? = null,
    val address: Address? = null,
    val roles: List<RoleIdentifier>? = null,
    val attributes: Map<String, String>? = null,
    val users: List<UserData>? = null,
    val apiKeys: List<ApiKeyData>? = null
)
