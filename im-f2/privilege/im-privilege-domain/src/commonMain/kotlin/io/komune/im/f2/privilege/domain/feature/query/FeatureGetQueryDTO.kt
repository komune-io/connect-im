package io.komune.im.f2.privilege.domain.feature.query

import f2.dsl.fnc.F2Function
import io.komune.im.commons.model.FeatureIdentifier
import kotlin.js.JsExport
import kotlin.js.JsName

/**
 * Get a feature by identifier.
 * @d2 function
 * @parent [io.komune.im.f2.privilege.domain.D2FeaturePage]
 * @order 10
 */
typealias FeatureGetFunction = F2Function<FeatureGetQuery, FeatureGetResult>

/**
 * @d2 query
 * @parent [FeatureGetFunction]
 */
@JsExport
@JsName("FeatureGetQueryDTO")
interface FeatureGetQueryDTO {
    /**
     * Identifier of the feature to get.
     * @example [io.komune.im.f2.privilege.domain.feature.model.Feature.identifier]
     */
    val identifier: FeatureIdentifier
}
