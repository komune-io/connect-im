package io.komune.im.f2.organization.domain.command

import f2.dsl.cqrs.Event
import io.komune.im.commons.model.OrganizationId
import kotlin.js.JsExport
import kotlin.js.JsName

/**
 * @d2 event
 * @parent [OrganizationUpdateFunction]
 */
@JsExport
@JsName("OrganizationUpdatedResultDTO")
interface OrganizationUpdatedResultDTO: Event {
    /**
     * Id of the updated organization.
     */
    val id: OrganizationId
}
