package io.komune.im.f2.organization.domain.command

import io.komune.im.commons.model.OrganizationId
import kotlin.js.JsExport
import kotlinx.serialization.Serializable

/**
 * @d2 command
 * @parent [OrganizationDisableFunction]
 */
@JsExport
@Serializable
data class OrganizationDisableCommand(
    override val id: OrganizationId,
    override val disabledBy: String?,
    override val anonymize: Boolean,
    override val attributes: Map<String, String>?,
    override val userAttributes: Map<String, String>?
): OrganizationDisableCommandDTO
