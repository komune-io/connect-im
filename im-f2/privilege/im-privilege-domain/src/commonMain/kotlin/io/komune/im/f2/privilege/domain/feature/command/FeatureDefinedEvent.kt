package io.komune.im.f2.privilege.domain.feature.command

import io.komune.im.commons.model.FeatureIdentifier
import kotlin.js.JsExport
import kotlinx.serialization.Serializable

/**
 * @d2 inherit
 */
@JsExport
@Serializable
data class FeatureDefinedEvent(
    override val identifier: FeatureIdentifier
): FeatureDefinedEventDTO
