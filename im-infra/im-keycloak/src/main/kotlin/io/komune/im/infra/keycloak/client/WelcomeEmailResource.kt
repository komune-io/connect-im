package io.komune.im.infra.keycloak.client

import io.komune.im.keycloak.plugin.domain.model.KeycloakPluginIds
import jakarta.ws.rs.Path
import jakarta.ws.rs.PathParam

internal interface WelcomeEmailResource {
    @Path("admin/realms/{realm}/${KeycloakPluginIds.WELCOME_EMAIL}/users/{id}")
    fun user(
        @PathParam("realm") realm: String,
        @PathParam("id") id: String,
    ): WelcomeEmailUserResource
}
