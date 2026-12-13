package io.komune.im.keycloak.plugin.db.schema.migration

import org.jboss.logging.Logger
import org.keycloak.Config
import org.keycloak.models.AdminRoles
import org.keycloak.models.ClientModel
import org.keycloak.models.ClientScopeModel
import org.keycloak.models.Constants
import org.keycloak.models.KeycloakSession
import org.keycloak.models.RealmModel
import org.keycloak.models.RoleModel

/**
 * Since Keycloak 26.8.2 the Admin REST API rejects tokens that lack the `kc-admin-api` client scope.
 * Keycloak's own migration creates the scope in every realm but gives it only to its built-in admin
 * clients, so service accounts created by IM before the upgrade lose access to the Admin API.
 *
 * This runs after Keycloak's migrations, on every start, and gives the scope as a default client
 * scope to every service-account client allowed to call the Admin API that does not hold it yet.
 */
object AdminApiClientScopeMigration {

    private val logger: Logger = Logger.getLogger(AdminApiClientScopeMigration::class.java)

    fun migrate(session: KeycloakSession, adminRealmName: String = Config.getAdminRealm()): List<ClientModel> {
        val realms = session.realms().realmsStream.toList()
        return realms.flatMap { realm ->
            session.context.realm = realm
            try {
                session.migrate(realm, realms, adminRealmName)
            } finally {
                session.context.realm = null
            }
        }
    }

    private fun KeycloakSession.migrate(
        realm: RealmModel,
        realms: List<RealmModel>,
        adminRealmName: String,
    ): List<ClientModel> {
        val scope = realm.adminApiScope() ?: return emptyList()
        val adminRoles = adminApiRoles(realm, realms, adminRealmName)
        return realm.clientsStream
            .filter { client -> client.isServiceAccountsEnabled && !client.holds(scope) }
            .filter { client -> canCallAdminApi(client, adminRoles) }
            .toList()
            .onEach { client ->
                client.addClientScope(scope, true)
                logger.infof(
                    "Added client scope [%s] to client [%s] of realm [%s]",
                    scope.name, client.clientId, realm.name
                )
            }
    }

    private fun RealmModel.adminApiScope(): ClientScopeModel? =
        clientScopesStream.filter { it.name == Constants.KEYCLOAK_ADMIN_API_SCOPE }.findFirst().orElse(null)

    private fun ClientModel.holds(scope: ClientScopeModel): Boolean =
        getClientScopes(true).containsKey(scope.name) || getClientScopes(false).containsKey(scope.name)

    private fun adminApiRoles(
        realm: RealmModel,
        realms: List<RealmModel>,
        adminRealmName: String,
    ): List<RoleModel> = if (realm.name == adminRealmName) {
        listOfNotNull(realm.getRole(AdminRoles.ADMIN), realm.getRole(AdminRoles.CREATE_REALM)) +
            realms.flatMap { it.masterAdminClient?.rolesStream?.toList().orEmpty() }
    } else {
        realm.getClientByClientId(Constants.REALM_MANAGEMENT_CLIENT_ID)?.rolesStream?.toList().orEmpty()
    }

    private fun KeycloakSession.canCallAdminApi(client: ClientModel, adminRoles: List<RoleModel>): Boolean {
        val serviceAccount = users().getServiceAccount(client) ?: return false
        return adminRoles.any(serviceAccount::hasRole)
    }
}
