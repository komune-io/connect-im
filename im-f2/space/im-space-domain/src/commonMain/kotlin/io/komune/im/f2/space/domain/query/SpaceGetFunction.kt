package io.komune.im.f2.space.domain.query

import f2.dsl.cqrs.Query
import f2.dsl.fnc.F2Function
import io.komune.im.commons.model.SpaceIdentifier
import kotlin.js.JsExport
import kotlin.js.JsName

/**
 * Get a space by ID.
 * @d2 function
 * @parent [io.komune.im.space.domain.D2SpacePage]
 * @order 10
 */
typealias SpaceGetFunction = F2Function<SpaceGetQuery, SpaceGetResult>

@JsExport
@JsName("SpaceGetQueryDTO")
interface SpaceGetQueryDTO: Query {
    val id: SpaceIdentifier
}
