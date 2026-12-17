package io.komune.im.f2.organization.domain.query

import io.komune.im.f2.organization.domain.model.OrganizationRef
import kotlin.js.JsExport
import kotlinx.serialization.Serializable

/**
 * @d2 result
 * @parent [OrganizationRefListFunction]
 */
@JsExport
@Serializable
data class OrganizationRefListResult(
    /**
     * All Organization Refs.
     */
    override val items: List<OrganizationRef>
): OrganizationRefListResultDTO
