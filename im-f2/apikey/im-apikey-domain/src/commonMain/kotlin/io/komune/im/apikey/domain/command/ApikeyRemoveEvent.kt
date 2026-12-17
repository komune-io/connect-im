package io.komune.im.apikey.domain.command

import io.komune.im.apikey.domain.model.ApiKeyId
import io.komune.im.commons.model.OrganizationId
import kotlin.js.JsExport
import kotlinx.serialization.Serializable

/**
 * @d2 event
 * @parent [ApikeyRemoveFunction]
 */
@JsExport
@Serializable
data class ApikeyRemoveEvent(
    /**
     * Id of the apikey.
     */
    override val id: ApiKeyId,
    /**
     * Identifier of the organizationId.
     */
    override val organizationId: OrganizationId
): ApikeyRemoveEventDTO
