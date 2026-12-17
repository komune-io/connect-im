package io.komune.im.script.space.create.config

import org.keycloak.events.EventType

data class EventWebhookConfig(
    val url: String,
    val secret: String?,
    val events: List<EventType>?
)
