package io.komune.im.f2.organization.domain.query

import f2.dsl.cqrs.Event
import io.komune.im.f2.organization.domain.model.OrganizationDTO
import kotlin.js.JsExport

/**
 * @d2 result
 * @parent [OrganizationGetFunction]
 */
@JsExport
interface OrganizationGetResultDTO: Event {
    /**
     * The organization matching the given id, or null if it does not exist.
     */
    val item: OrganizationDTO?
}
