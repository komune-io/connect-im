package io.komune.im.f2.privilege.domain.feature.command

import io.komune.im.commons.model.FeatureIdentifier
import kotlin.js.JsExport
import kotlinx.serialization.Serializable

/**
 * @d2 inherit
 */
@JsExport
@Serializable
data class FeatureDefineCommand(
    override val identifier: FeatureIdentifier,
    override val description: String,
): FeatureDefineCommandDTO
