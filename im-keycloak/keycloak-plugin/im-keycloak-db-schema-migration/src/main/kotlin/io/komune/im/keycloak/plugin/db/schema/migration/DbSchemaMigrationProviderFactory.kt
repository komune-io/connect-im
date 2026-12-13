package io.komune.im.keycloak.plugin.db.schema.migration

import io.komune.im.keycloak.plugin.domain.model.KeycloakPluginIds
import org.jboss.logging.Logger
import org.keycloak.Config
import org.keycloak.connections.jpa.entityprovider.JpaEntityProvider
import org.keycloak.connections.jpa.entityprovider.JpaEntityProviderFactory
import org.keycloak.models.KeycloakSession
import org.keycloak.models.KeycloakSessionFactory
import org.keycloak.models.utils.KeycloakModelUtils
import org.keycloak.models.utils.PostMigrationEvent

class DbSchemaMigrationProviderFactory: JpaEntityProviderFactory {

    private val logger: Logger = Logger.getLogger(DbSchemaMigrationProviderFactory::class.java)

    override fun create(p0: KeycloakSession?): JpaEntityProvider = DbSchemaMigrationProvider()

    override fun init(config: Config.Scope) { /* No-op */ }
    override fun postInit(factory: KeycloakSessionFactory) {
        factory.register { event ->
            if (event is PostMigrationEvent) {
                migrateAdminApiClientScope(factory)
            }
        }
    }

    // A failure must not stop Keycloak from starting: the next start retries.
    @Suppress("TooGenericExceptionCaught")
    private fun migrateAdminApiClientScope(factory: KeycloakSessionFactory) {
        try {
            KeycloakModelUtils.runJobInTransaction(factory) { session ->
                val _ = AdminApiClientScopeMigration.migrate(session)
            }
        } catch (e: RuntimeException) {
            logger.warn("Could not add the Admin API client scope to admin clients", e)
        }
    }

    override fun getId(): String = KeycloakPluginIds.DB_SCHEMA_MIGRATION
    override fun close() { /* No-op */ }
}
