package io.komune.im.apikey.domain.command

import f2.dsl.cqrs.Command
import f2.dsl.fnc.F2Function
import io.komune.im.commons.model.OrganizationId
import io.komune.im.commons.model.RoleIdentifier
import kotlin.js.JsExport

/**
 * Create an API key for an apikey.
 * @d2 function
 * @parent [io.komune.im.apikey.domain.D2ApiKeyPage]
 * @order 60
 */
typealias ApiKeyOrganizationAddFunction = F2Function<ApiKeyOrganizationAddKeyCommand, ApiKeyOrganizationAddedEvent>

/**
 * @d2 command
 * @parent [ApiKeyOrganizationAddFunction]
 */
@JsExport
interface ApiKeyOrganizationAddCommandDTO: Command {
    /**
     * Id of the organization.
     */
    val organizationId: OrganizationId

    /**
     * Name of the key.
     */
    val name: String

    /**
     * Secret of the key.
     */
    val secret: String?

    /**
     * Roles to assign to the key.
     * @example [["tr_orchestrator_user"]]
     */
    val roles: List<RoleIdentifier>
}
