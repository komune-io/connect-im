package io.komune.im.f2.space.domain.query

import io.komune.im.commons.model.SpaceIdentifier
import kotlin.js.JsExport
import kotlinx.serialization.Serializable

/**
 * @d2 query
 * @parent [SpaceGetFunction]
 */
@JsExport
@Serializable
data class SpaceGetQuery(
    /**
     * Identifier of the space.
     */
    override val id: SpaceIdentifier
): SpaceGetQueryDTO
