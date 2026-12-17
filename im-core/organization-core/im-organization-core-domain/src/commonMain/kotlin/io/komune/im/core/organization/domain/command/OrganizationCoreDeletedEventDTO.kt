package io.komune.im.core.organization.domain.command

import f2.dsl.cqrs.Event
import io.komune.im.commons.model.OrganizationId
import kotlin.js.JsExport

/**
 * @d2 event
 */
@JsExport
interface OrganizationCoreDeletedEventDTO: Event {
    /**
     * Id of the deleted organization.
     */
    val id: OrganizationId
}
