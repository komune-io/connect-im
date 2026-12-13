package io.komune.im.keycloak.plugin.db.schema.migration

import java.util.stream.Stream
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.mockito.ArgumentMatchers.any
import org.mockito.ArgumentMatchers.anyBoolean
import org.mockito.Mockito.doAnswer
import org.mockito.Mockito.mock
import org.mockito.Mockito.`when`
import org.keycloak.models.ClientModel
import org.keycloak.models.ClientScopeModel
import org.keycloak.models.KeycloakContext
import org.keycloak.models.KeycloakSession
import org.keycloak.models.RealmModel
import org.keycloak.models.RealmProvider
import org.keycloak.models.RoleModel
import org.keycloak.models.UserModel
import org.keycloak.models.UserProvider

class AdminApiClientScopeMigrationTest {

    private val serviceAccounts = mutableMapOf<ClientModel, UserModel>()
    private val clientRealms = mutableMapOf<ClientModel, RealmModel>()

    @Test
    fun `gives the scope to the root client holding the master admin realm role`() {
        val master = Realm("master")
        val admin = master.realmRole("admin")
        val root = master.client("im-root-platform", heldRoles = setOf(admin))

        val changed = migrate(master)

        assertThat(changed).containsExactly(root.model)
        assertThat(root.defaults).containsKey(ADMIN_API_SCOPE)
    }

    @Test
    fun `gives the scope in master to a client holding a role of a realm admin client`() {
        val master = Realm("master")
        val space = Realm("space")
        val spaceRealmClient = master.client("space-realm", serviceAccounts = false)
        val manageUsers = spaceRealmClient.role("manage-users")
        space.masterAdminClient = spaceRealmClient
        val creator = master.client("creator", heldRoles = setOf(master.realmRole("create-realm")))
        val spaceAdmin = master.client("space-admin", heldRoles = setOf(manageUsers))

        val changed = migrate(master, space)

        assertThat(changed).containsExactlyInAnyOrder(creator.model, spaceAdmin.model)
    }

    @Test
    fun `gives the scope in a realm to a client holding a realm-management role`() {
        val space = Realm("space")
        val realmManagement = space.client("realm-management", serviceAccounts = false)
        val viewUsers = realmManagement.role("view-users")
        val app = space.client("app", heldRoles = setOf(viewUsers))

        val changed = migrate(space)

        assertThat(changed).containsExactly(app.model)
    }

    @Test
    fun `leaves clients that cannot call the admin api`() {
        val space = Realm("space")
        val realmManagement = space.client("realm-management", serviceAccounts = false)
        val viewUsers = realmManagement.role("view-users")
        val _ = space.client("plain-service-account", heldRoles = setOf(space.realmRole("user")))
        val _ = space.client("web", serviceAccounts = false, heldRoles = setOf(viewUsers))

        assertThat(migrate(space)).isEmpty()
    }

    @Test
    fun `leaves clients that already hold the scope as default or optional`() {
        val space = Realm("space")
        val viewUsers = space.client("realm-management", serviceAccounts = false).role("view-users")
        val asDefault = space.client("as-default", heldRoles = setOf(viewUsers))
        asDefault.defaults[ADMIN_API_SCOPE] = space.scope
        val asOptional = space.client("as-optional", heldRoles = setOf(viewUsers))
        asOptional.optionals[ADMIN_API_SCOPE] = space.scope

        assertThat(migrate(space)).isEmpty()
        assertThat(asOptional.defaults).doesNotContainKey(ADMIN_API_SCOPE)
    }

    @Test
    fun `changes nothing on a second run`() {
        val master = Realm("master")
        val _ = master.client("im-root-platform", heldRoles = setOf(master.realmRole("admin")))

        assertThat(migrate(master)).hasSize(1)
        assertThat(migrate(master)).isEmpty()
    }

    @Test
    fun `does nothing in a realm without the admin api scope`() {
        val master = Realm("master", withScope = false)
        val root = master.client("im-root-platform", heldRoles = setOf(master.realmRole("admin")))

        assertThat(migrate(master)).isEmpty()
        assertThat(root.defaults).isEmpty()
    }

    private fun migrate(vararg realms: Realm): List<ClientModel> {
        val realmProvider = mock(RealmProvider::class.java)
        `when`(realmProvider.realmsStream).thenAnswer { realms.map(Realm::model).stream() }
        val context = mock(KeycloakContext::class.java)
        var boundRealm: RealmModel? = null
        doAnswer { invocation -> boundRealm = invocation.getArgument(0); null }.`when`(context).realm = any()
        val userProvider = mock(UserProvider::class.java)
        `when`(userProvider.getServiceAccount(any())).thenAnswer { invocation ->
            val client: ClientModel = invocation.getArgument(0)
            require(boundRealm != null && boundRealm == clientRealms[client]) { "Session not bound to a realm" }
            serviceAccounts[client]
        }
        val session = mock(KeycloakSession::class.java)
        `when`(session.realms()).thenReturn(realmProvider)
        `when`(session.users()).thenReturn(userProvider)
        `when`(session.context).thenReturn(context)
        return AdminApiClientScopeMigration.migrate(session, adminRealmName = "master")
    }

    private inner class Realm(name: String, withScope: Boolean = true) {
        val model: RealmModel = mock(RealmModel::class.java)
        val scope: ClientScopeModel = namedScope(ADMIN_API_SCOPE)
        private val clients = mutableListOf<Client>()
        private val roles = mutableMapOf<String, RoleModel>()
        var masterAdminClient: Client? = null

        init {
            `when`(model.name).thenReturn(name)
            `when`(model.clientScopesStream).thenAnswer {
                Stream.of(namedScope("profile"), *listOfNotNull(scope.takeIf { withScope }).toTypedArray())
            }
            `when`(model.clientsStream).thenAnswer { clients.map(Client::model).stream() }
            `when`(model.getClientByClientId(any())).thenAnswer { invocation ->
                clients.firstOrNull { it.clientId == invocation.getArgument(0) }?.model
            }
            `when`(model.getRole(any())).thenAnswer { roles[it.getArgument(0)] }
            `when`(model.masterAdminClient).thenAnswer { masterAdminClient?.model }
        }

        fun realmRole(name: String): RoleModel = mock(RoleModel::class.java).also { roles[name] = it }

        fun client(
            clientId: String,
            serviceAccounts: Boolean = true,
            heldRoles: Set<RoleModel> = emptySet(),
        ) = Client(clientId, serviceAccounts, heldRoles).also { client ->
            clients += client
            clientRealms[client.model] = model
        }
    }

    private inner class Client(val clientId: String, serviceAccountsEnabled: Boolean, heldRoles: Set<RoleModel>) {
        val model: ClientModel = mock(ClientModel::class.java)
        val defaults = mutableMapOf<String, ClientScopeModel>()
        val optionals = mutableMapOf<String, ClientScopeModel>()
        private val roles = mutableListOf<RoleModel>()

        init {
            `when`(model.clientId).thenReturn(clientId)
            `when`(model.isServiceAccountsEnabled).thenReturn(serviceAccountsEnabled)
            `when`(model.getClientScopes(anyBoolean())).thenAnswer { invocation ->
                if (invocation.getArgument(0)) defaults.toMap() else optionals.toMap()
            }
            doAnswer { invocation ->
                val scope: ClientScopeModel = invocation.getArgument(0)
                (if (invocation.getArgument(1)) defaults else optionals)[scope.name] = scope
                null
            }.`when`(model).addClientScope(any(), anyBoolean())
            `when`(model.rolesStream).thenAnswer { Stream.of(*roles.toTypedArray()) }
            if (serviceAccountsEnabled) {
                val user = mock(UserModel::class.java)
                `when`(user.hasRole(any())).thenAnswer { it.getArgument<RoleModel>(0) in heldRoles }
                serviceAccounts[model] = user
            }
        }

        fun role(name: String): RoleModel = mock(RoleModel::class.java).also { role ->
            `when`(role.name).thenReturn(name)
            roles += role
        }
    }

    private fun namedScope(name: String): ClientScopeModel = mock(ClientScopeModel::class.java).also {
        `when`(it.name).thenReturn(name)
    }

    companion object {
        private const val ADMIN_API_SCOPE = "kc-admin-api"
    }
}
