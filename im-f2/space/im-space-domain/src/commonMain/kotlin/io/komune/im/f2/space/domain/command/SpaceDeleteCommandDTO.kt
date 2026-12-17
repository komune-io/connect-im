package io.komune.im.f2.space.domain.command

import f2.dsl.cqrs.Command
import f2.dsl.fnc.F2Function
import io.komune.im.commons.model.SpaceIdentifier
import kotlin.js.JsExport
import kotlin.js.JsName

/**
 * Delete a space (but not its users).
 * @d2 function
 * @parent [io.komune.im.space.domain.D2SpacePage]
 * @order 50
 */
typealias SpaceDeleteFunction = F2Function<SpaceDeleteCommand, SpaceDeletedEvent>

@JsExport
@JsName("SpaceDeleteCommandDTO")
interface SpaceDeleteCommandDTO: Command {
    val id: SpaceIdentifier
}
