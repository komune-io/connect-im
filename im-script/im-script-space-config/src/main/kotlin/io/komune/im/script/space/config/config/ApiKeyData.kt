package io.komune.im.script.space.config.config

import io.komune.im.commons.model.RoleIdentifier

data class ApiKeyData(
    val name: String,
    val secret: String? = null,
    val roles: List<RoleIdentifier>? = null
)
