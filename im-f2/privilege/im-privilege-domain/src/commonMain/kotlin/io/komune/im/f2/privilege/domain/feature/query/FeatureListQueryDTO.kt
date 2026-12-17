package io.komune.im.f2.privilege.domain.feature.query

import f2.dsl.fnc.F2Function
import kotlin.js.JsExport
import kotlin.js.JsName

/**
 * Get a list of features.
 * @d2 function
 * @parent [io.komune.im.f2.privilege.domain.D2FeaturePage]
 * @order 20
 */
typealias FeatureListFunction = F2Function<FeatureListQuery, FeatureListResult>

/**
 * @d2 query
 * @parent [FeatureListFunction]
 */
@JsExport
@JsName("FeatureListQueryDTO")
interface FeatureListQueryDTO
