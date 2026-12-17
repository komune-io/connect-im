package io.komune.im.apikey.domain.command

import io.komune.im.apikey.domain.model.ApiKeyId
import io.komune.im.apikey.domain.model.ApiKeyIdentifier
import io.komune.im.commons.model.OrganizationId
import kotlin.js.JsExport
import kotlinx.serialization.Serializable

/**
 * @d2 inherit
 */
@JsExport
@Serializable
data class ApiKeyOrganizationAddedEvent(
    override val id: ApiKeyId,
    override val organizationId: OrganizationId,
    override val keyIdentifier: ApiKeyIdentifier,
    override val keySecret: String
): ApiKeyAddedEventDTO
