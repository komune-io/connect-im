package io.komune.im.script.space.config.config

import io.komune.im.commons.model.RoleIdentifier

data class UserData(
    val email: String,
    val password: String?,
    val firstname: String,
    val lastname: String,
    val roles: List<RoleIdentifier>,
    val attributes: Map<String, String>?
)
