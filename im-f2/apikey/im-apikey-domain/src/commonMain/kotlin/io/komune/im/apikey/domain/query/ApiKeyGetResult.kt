package io.komune.im.apikey.domain.query

import io.komune.im.apikey.domain.model.ApiKey
import kotlin.js.JsExport
import kotlinx.serialization.Serializable

/**
 * @d2 inherit
 */
@JsExport
@Serializable
data class ApiKeyGetResult(
    override val item: ApiKey?
): ApiKeyGetResultDTO
