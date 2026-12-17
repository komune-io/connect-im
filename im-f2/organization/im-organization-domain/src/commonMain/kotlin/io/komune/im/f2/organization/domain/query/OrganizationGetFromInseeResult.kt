package io.komune.im.f2.organization.domain.query

import io.komune.im.f2.organization.domain.model.Organization
import kotlin.js.JsExport
import kotlinx.serialization.Serializable

/**
 * @d2 result
 * @parent [OrganizationGetFromInseeFunction]
 */
@JsExport
@Serializable
data class OrganizationGetFromInseeResult(
    /**
     * The organization.
     */
    override val item: Organization?
): OrganizationGetFromInseeResultDTO
