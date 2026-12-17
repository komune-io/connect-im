package io.komune.im.infra.keycloak.client

import jakarta.ws.rs.Consumes
import jakarta.ws.rs.PUT
import jakarta.ws.rs.QueryParam
import jakarta.ws.rs.core.MediaType

internal interface WelcomeEmailUserResource {
    @PUT
    @Consumes(MediaType.APPLICATION_JSON)
    fun send(
        @QueryParam("client_id") clientId: String?,
        @QueryParam("redirect_uri") redirectUri: String?,
        @QueryParam("lifespan") lifespan: Int,
        actions: List<String>
    )
}
