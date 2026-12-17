package io.komune.im.apikey.domain.command

import io.komune.im.apikey.domain.model.ApiKeyId
import kotlin.js.JsExport
import kotlinx.serialization.Serializable

/**
 * @d2 command
 * @parent [ApikeyRemoveFunction]
 */
@JsExport
@Serializable
data class ApikeyRemoveCommand(
    /**
     * Id of the apikey.
     */
    override val id: ApiKeyId
): ApikeyRemoveCommandDTO
