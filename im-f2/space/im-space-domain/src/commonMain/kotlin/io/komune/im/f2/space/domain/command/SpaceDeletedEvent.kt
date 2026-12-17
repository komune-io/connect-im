package io.komune.im.f2.space.domain.command

import io.komune.im.commons.model.SpaceIdentifier
import kotlin.js.JsExport
import kotlinx.serialization.Serializable

/**
 * @d2 event
 * @parent [SpaceDeleteFunction]
 */
@JsExport
@Serializable
data class SpaceDeletedEvent(
    /**
     * Identifier of the deleted space.
     */
    override val id: SpaceIdentifier,
): SpaceDeletedEventDTO
