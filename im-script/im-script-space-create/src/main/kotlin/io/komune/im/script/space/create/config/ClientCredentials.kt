package io.komune.im.script.space.create.config

import io.komune.im.commons.model.ClientIdentifier

data class ClientCredentials(
    val clientId: ClientIdentifier?,
    val clientSecret: String
)
