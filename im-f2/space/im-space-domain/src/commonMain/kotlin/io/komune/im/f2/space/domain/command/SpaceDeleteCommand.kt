package io.komune.im.f2.space.domain.command

import io.komune.im.commons.model.SpaceIdentifier
import kotlin.js.JsExport
import kotlinx.serialization.Serializable

/**
 * @d2 command
 * @parent [SpaceDeleteFunction]
 */
@JsExport
@Serializable
data class SpaceDeleteCommand(
    /**
     * Identifier of the space to delete.
     */
    override val id: SpaceIdentifier
): SpaceDeleteCommandDTO
