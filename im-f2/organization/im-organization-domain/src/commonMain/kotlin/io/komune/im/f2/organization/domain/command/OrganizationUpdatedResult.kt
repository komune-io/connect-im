package io.komune.im.f2.organization.domain.command

import io.komune.im.commons.model.OrganizationId
import kotlin.js.JsExport
import kotlinx.serialization.Serializable

@JsExport
@Serializable
data class OrganizationUpdatedResult(
    override val id: OrganizationId
): OrganizationUpdatedResultDTO
