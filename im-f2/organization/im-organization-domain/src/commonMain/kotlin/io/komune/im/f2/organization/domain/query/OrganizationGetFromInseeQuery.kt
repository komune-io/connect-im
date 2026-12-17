package io.komune.im.f2.organization.domain.query

import kotlin.js.JsExport
import kotlinx.serialization.Serializable

/**
 * @d2 query
 * @parent [OrganizationGetFromInseeFunction]
 */
@JsExport
@Serializable
data class OrganizationGetFromInseeQuery(
    /**
     * Siret number of the organization.
     * @example [io.komune.im.f2.organization.domain.model.Organization.siret]
     */
    override val siret: String
): OrganizationGetFromInseeQueryDTO
