package io.komune.im.f2.space.domain.command

import f2.dsl.cqrs.Event
import io.komune.im.commons.model.SpaceIdentifier
import kotlin.js.JsExport

/**
 * @d2 event
 * @parent [SpaceDefineFunction]
 */
@JsExport
interface SpaceDefinedEventDTO: Event {
    /**
     * Identifier of the defined space.
     */
    val identifier: SpaceIdentifier
}
