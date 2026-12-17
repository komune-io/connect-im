package io.komune.im.f2.privilege.domain.feature.model

import io.komune.im.commons.model.FeatureId
import io.komune.im.commons.model.FeatureIdentifier
import io.komune.im.core.privilege.domain.model.PrivilegeType
import kotlin.js.JsExport
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.Serializable

/**
 * @d2 inherit
 */
@JsExport
@Serializable
data class Feature(
    override val id: FeatureId,
    override val identifier: FeatureIdentifier,
    override val description: String,
    @EncodeDefault(EncodeDefault.Mode.ALWAYS)
    override val type: String = PrivilegeType.FEATURE.name,
): FeatureDTO
