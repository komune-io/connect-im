package io.komune.im.apikey.domain.query

import io.komune.im.apikey.domain.model.ApiKeyId
import kotlin.js.JsExport
import kotlinx.serialization.Serializable

/**
 * @d2 inherit
 */
@JsExport
@Serializable
data class ApiKeyGetQuery(
    override val id: ApiKeyId
): ApiKeyGetQueryDTO
