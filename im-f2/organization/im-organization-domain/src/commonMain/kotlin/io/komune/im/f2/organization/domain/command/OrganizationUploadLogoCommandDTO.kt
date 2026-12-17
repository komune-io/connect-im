package io.komune.im.f2.organization.domain.command

import f2.dsl.cqrs.Command
import f2.dsl.fnc.F2Function
import io.komune.im.commons.model.OrganizationId
import kotlin.js.JsExport
import kotlin.js.JsName

/**
 * Update the logo of an organization.
 * @d2 function
 * @parent [io.komune.im.f2.organization.domain.D2OrganizationPage]
 * @order 30
 */
typealias OrganizationUploadLogoFunction = F2Function<OrganizationUploadLogoCommand, OrganizationUploadedLogoEvent>

@JsExport
@JsName("OrganizationUploadLogoCommandDTO")
interface OrganizationUploadLogoCommandDTO: Command {
    val id: OrganizationId
}
