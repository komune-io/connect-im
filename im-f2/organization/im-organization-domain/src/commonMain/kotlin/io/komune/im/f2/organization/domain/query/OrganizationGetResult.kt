package io.komune.im.f2.organization.domain.query

import io.komune.im.f2.organization.domain.model.Organization
import kotlin.js.JsExport
import kotlinx.serialization.Serializable

/**
 * @d2 inherit
 */
@JsExport
@Serializable
data class OrganizationGetResult(
    override val item: Organization?
): OrganizationGetResultDTO
