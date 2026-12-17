package io.komune.im.f2.space.domain.query

import f2.dsl.cqrs.Query
import f2.dsl.fnc.F2Function
import kotlin.js.JsExport
import kotlin.js.JsName

/**
 * Get a page of spaces.
 * @d2 function
 * @parent [io.komune.im.space.domain.D2SpacePage]
 * @order 30
 */
typealias SpacePageFunction = F2Function<SpacePageQuery, SpacePageResult>

/**
 * TODO Use PageQueryDTO and sub filter object.
 */
@JsExport
@JsName("SpacePageQueryDTO")
interface SpacePageQueryDTO: Query {
    val search: String?
    val page: Int?
    val size: Int?
}
