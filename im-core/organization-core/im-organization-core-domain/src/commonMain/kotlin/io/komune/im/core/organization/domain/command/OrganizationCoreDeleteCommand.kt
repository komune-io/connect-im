package io.komune.im.core.organization.domain.command

import io.komune.im.commons.model.OrganizationId
import kotlin.js.JsExport
import kotlinx.serialization.Serializable

/**
 * @d2 inherit
 */
@JsExport
@Serializable
data class OrganizationCoreDeleteCommand(
    override val id: OrganizationId
): OrganizationCoreDeleteCommandDTO
