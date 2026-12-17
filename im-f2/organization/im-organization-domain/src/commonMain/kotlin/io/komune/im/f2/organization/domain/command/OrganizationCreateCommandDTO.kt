package io.komune.im.f2.organization.domain.command

import f2.dsl.cqrs.Command
import f2.dsl.fnc.F2Function
import io.komune.im.commons.model.AddressDTO
import io.komune.im.commons.model.OrganizationId
import kotlin.js.JsExport

/**
 * Create a new organization.
 * @d2 function
 * @parent [io.komune.im.f2.organization.domain.D2OrganizationPage]
 * @order 10
 */
typealias OrganizationCreateFunction = F2Function<OrganizationCreateCommand, OrganizationCreatedEvent>

/**
 * @d2 command
 * @parent [OrganizationCreateFunction]
 */
@JsExport
interface OrganizationCreateCommandDTO: Command {
    /**
     * Siret number of the organization.
     * @example [io.komune.im.f2.organization.domain.model.Organization.siret]
     */
    val siret: String?

    /**
     * Official name of the organization.
     * @example [io.komune.im.f2.organization.domain.model.Organization.name]
     */
    val name: String

    /**
     * Description of the organization.
     * @example [io.komune.im.f2.organization.domain.model.Organization.description]
     */
    val description: String?

    /**
     * Address of the organization.
     */
    val address: AddressDTO?

    /**
     * Website of the organization.
     * @example [io.komune.im.f2.organization.domain.model.Organization.website]
     */
    val website: String?

    /**
     * Effective roles assigned to the organization. Multiple effective roles can be contained in a role.
     * @example [io.komune.im.f2.organization.domain.model.Organization.roles]
     */
    val roles: List<String>?

    /**
     * The identifier of a larger organization that this organization is a subOrganization of, if any.
     */
    val parentOrganizationId: OrganizationId?

    /**
     * Additional arbitrary attributes assigned to the organization.
     * @example [io.komune.im.f2.organization.domain.model.Organization.attributes]
     */
    val attributes: Map<String, String>?

    /**
     * @ref [io.komune.im.f2.organization.domain.model.Organization.status]
     * @default "PENDING"
     */
    val status: String?
}
