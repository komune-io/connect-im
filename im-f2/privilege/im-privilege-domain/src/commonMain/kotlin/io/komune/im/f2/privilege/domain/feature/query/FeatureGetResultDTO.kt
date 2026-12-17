package io.komune.im.f2.privilege.domain.feature.query

import io.komune.im.f2.privilege.domain.feature.model.FeatureDTO
import kotlin.js.JsExport
import kotlin.js.JsName

/**
 * @d2 result
 * @parent [FeatureGetFunction]
 */
@JsExport
@JsName("FeatureGetResultDTO")
interface FeatureGetResultDTO {
    /**
     * Feature matching the given identifier, or null if not found.
     */
    val item: FeatureDTO?
}
