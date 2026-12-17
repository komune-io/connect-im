package io.komune.im.f2.privilege.domain.feature.query

import io.komune.im.commons.model.FeatureIdentifier
import kotlin.js.JsExport
import kotlinx.serialization.Serializable

@JsExport
@Serializable
data class FeatureGetQuery(
    override val identifier: FeatureIdentifier
): FeatureGetQueryDTO
