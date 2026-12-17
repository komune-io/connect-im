package io.komune.im.apikey.domain.command

import f2.dsl.cqrs.Event
import io.komune.im.apikey.domain.model.ApiKeyId
import io.komune.im.apikey.domain.model.ApiKeyIdentifier
import io.komune.im.commons.model.OrganizationId
import kotlin.js.JsExport

/**
 * @d2 event
 * @parent [ApiKeyOrganizationAddFunction]
 */
@JsExport
interface ApiKeyAddedEventDTO: Event {
    /**
     * Id of the new key.
     */
    val organizationId: OrganizationId

    /**
     * Id of the organization.
     */
    val id: ApiKeyId

    /**
     * Identifier of the new key.
     */
    val keyIdentifier: ApiKeyIdentifier

    /**
     * Secret of the new key.
     */
    val keySecret: String
}
