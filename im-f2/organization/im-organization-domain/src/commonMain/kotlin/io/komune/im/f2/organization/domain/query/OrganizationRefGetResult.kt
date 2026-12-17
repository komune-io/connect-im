package io.komune.im.f2.organization.domain.query

import io.komune.im.f2.organization.domain.model.OrganizationRef
import kotlin.js.JsExport
import kotlinx.serialization.Serializable

/**
 * @d2 inherit
 */
@JsExport
@Serializable
data class OrganizationRefGetResult(
    override val item: OrganizationRef?
): OrganizationRefGetResultDTO
