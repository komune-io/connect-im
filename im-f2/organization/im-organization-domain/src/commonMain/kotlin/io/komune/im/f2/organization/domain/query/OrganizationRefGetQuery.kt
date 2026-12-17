package io.komune.im.f2.organization.domain.query

import io.komune.im.commons.model.OrganizationId
import kotlin.js.JsExport
import kotlinx.serialization.Serializable

/**
 * @d2 inherit
 */
@JsExport
@Serializable
data class OrganizationRefGetQuery(
    override val id: OrganizationId
): OrganizationRefGetQueryDTO
