package io.komune.im.f2.organization.domain.command

import io.komune.im.commons.model.OrganizationId
import kotlin.js.JsExport
import kotlinx.serialization.Serializable

/**
 * @d2 event
 * @parent [OrganizationDisableFunction]
 */
@JsExport
@Serializable
data class OrganizationDisabledEvent(
    /**
     * Identifier of the disabled organization.
     */
    override val id: OrganizationId,

    /**
     * Identifiers of the disabled users within the organization.
     */
    override val userIds: List<String>
): OrganizationDisabledEventDTO
