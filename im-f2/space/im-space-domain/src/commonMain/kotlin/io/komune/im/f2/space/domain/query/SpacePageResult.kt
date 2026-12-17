package io.komune.im.f2.space.domain.query

import f2.dsl.cqrs.page.PagePagination
import io.komune.im.f2.space.domain.model.Space
import kotlin.js.JsExport
import kotlinx.serialization.Serializable

/**
 * @d2 result
 * @parent [SpacePageFunction]
 */
@JsExport
@Serializable
data class SpacePageResult(
    /**
     * List of spaces satisfying the requesting filters.
     * The size of the list is lesser or equal than the requested size.
     */
    override val items: List<Space>,
    /**
     * Represents pagination information for a page.
     */
    val pagination: PagePagination?,
    /**
     * The total amount of users satisfying the requesting filters.
     * @example 38
     */
    override val total: Int
): SpacePageResultDTO
