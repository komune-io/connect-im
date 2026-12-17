package io.komune.im.f2.privilege.domain.feature.query

import io.komune.im.f2.privilege.domain.feature.model.FeatureDTO
import kotlin.js.JsExport
import kotlin.js.JsName

/**
 * @d2 result
 * @parent [FeatureListFunction]
 */
@JsExport
@JsName("FeatureListResultDTO")
interface FeatureListResultDTO {
    /**
     * Features matching the filters.
     */
    val items: List<FeatureDTO>
}
