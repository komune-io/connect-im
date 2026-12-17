package io.komune.im.f2.space.domain.query

import kotlin.js.JsExport
import kotlinx.serialization.Serializable

/**
 * @d2 query
 * @parent [SpacePageFunction]
 */
@JsExport
@Serializable
data class SpacePageQuery(
    /**
     * Search string filtering on the name of the space.
     * @example "Komune"
     */
    override val search: String? = null,
    /**
     * Number of the page.
     * @example 0
     */
    override val page: Int? = null,
    /**
     * Size of the page.
     * @example 10
     */
    override val size: Int? = null,
): SpacePageQueryDTO
