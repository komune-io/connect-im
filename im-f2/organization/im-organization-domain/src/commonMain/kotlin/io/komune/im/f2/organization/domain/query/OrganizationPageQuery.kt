package io.komune.im.f2.organization.domain.query

import kotlin.js.JsExport
import kotlinx.serialization.Serializable

/**
 * @d2 result
 * @parent [OrganizationPageFunction]
 */
@JsExport
@Serializable
data class OrganizationPageQuery(
    override val name: String? = null,
    override val role: String? = null,
    override val attributes: Map<String, String>? = null,
    override val status: List<String>? = null,
    override val withDisabled: Boolean? = false,
    override val offset: Int?,
    override val limit: Int?,
    override val roles: List<String>? = null
): OrganizationPageQueryDTO
