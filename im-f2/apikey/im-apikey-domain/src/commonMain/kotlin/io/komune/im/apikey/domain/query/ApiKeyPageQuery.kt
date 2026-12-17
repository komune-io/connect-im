package io.komune.im.apikey.domain.query

import io.komune.im.commons.model.OrganizationId
import kotlin.js.JsExport
import kotlinx.serialization.Serializable

/**
 * @d2 inherit
 */
@JsExport
@Serializable
data class ApiKeyPageQuery(
    override val search: String? = null,
    override val organizationId: OrganizationId? = null,
    override val role: String? = null,
    override val attributes: Map<String, String>? = null,
    override val withDisabled: Boolean? = false,
    override val limit: Int? = 10,
    override val offset: Int? = 0
) : ApiKeyPageQueryDTO
