package io.komune.im.f2.user.domain.query

import io.komune.im.commons.model.OrganizationId
import kotlin.js.JsExport
import kotlinx.serialization.Serializable

/**
 * @d2 inherit
 */
@JsExport
@Serializable
data class UserPageQuery(
    override val organizationId: OrganizationId? = null,
    override val organizationName: String? = null,
    override val name: String? = null,
    override val email: String? = null,
    override val role: String? = null,
    override val attributes: Map<String, String>? = null,
    override val withDisabled: Boolean = false,
    override val roles: List<String>? = null,
    override val offset: Int? = null,
    override val limit: Int? = null
): UserPageQueryDTO
