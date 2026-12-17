package io.komune.im.f2.privilege.domain.feature.query

import io.komune.im.f2.privilege.domain.feature.model.Feature
import kotlin.js.JsExport
import kotlinx.serialization.Serializable

/**
 * @d2 inherit
 */
@JsExport
@Serializable
data class FeatureListResult(
    override val items: List<Feature>
): FeatureListResultDTO
