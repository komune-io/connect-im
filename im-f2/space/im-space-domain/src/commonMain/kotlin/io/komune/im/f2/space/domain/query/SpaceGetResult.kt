package io.komune.im.f2.space.domain.query

import io.komune.im.f2.space.domain.model.Space
import kotlin.js.JsExport
import kotlinx.serialization.Serializable

/**
 * @d2 result
 * @parent [SpaceGetFunction]
 */
@JsExport
@Serializable
data class SpaceGetResult(
    /**
     * The space.
     */
    override val item: Space?
): SpaceGetResultDTO
