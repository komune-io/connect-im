package io.komune.im.f2.space.domain.model

import io.komune.im.commons.model.SpaceIdentifier
import kotlin.js.JsExport
import kotlinx.serialization.Serializable

@JsExport
@Serializable
data class Space(
    override val identifier: SpaceIdentifier,
    override val displayName: String?,
    override val theme: String?,
    override val smtp: Map<String, String>?,
    override val locales: List<String>?
): SpaceDTO
