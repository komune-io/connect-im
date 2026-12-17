package io.komune.im.f2.organization.domain.query

import kotlin.js.JsExport
import kotlinx.serialization.Serializable

/**
 * @d2 query
 * @parent [OrganizationRefListFunction]
 */
@JsExport
@Serializable
data class OrganizationRefListQuery(
    /**
     * If false, filter out the disabled organizations. (default: false)
     * @example false
     */
    override val withDisabled: Boolean = false,
): OrganizationRefListQueryDTO
