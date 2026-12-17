package io.komune.im.apikey.domain.query

import io.komune.im.apikey.domain.model.ApiKey
import kotlin.js.JsExport
import kotlinx.serialization.Serializable

/**
 * @d2 inherit
 */
@JsExport
@Serializable
data class ApiKeyPageResult(
    override val items: List<ApiKey>,
    override val total: Int
) : ApiKeyPageResultDTO
