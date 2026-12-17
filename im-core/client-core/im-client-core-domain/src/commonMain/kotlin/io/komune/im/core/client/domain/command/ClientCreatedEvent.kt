package io.komune.im.core.client.domain.command

import io.komune.im.commons.model.ClientId
import io.komune.im.commons.model.ClientIdentifier

data class ClientCreatedEvent(
    val id: ClientId,
    val identifier: ClientIdentifier
)
