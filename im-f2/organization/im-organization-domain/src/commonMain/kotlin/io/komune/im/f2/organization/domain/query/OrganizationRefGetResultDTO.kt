package io.komune.im.f2.organization.domain.query

import f2.dsl.cqrs.Event
import io.komune.im.f2.organization.domain.model.OrganizationRefDTO
import kotlin.js.JsExport

/**
 * @d2 result
 * @parent [OrganizationRefGetFunction]
 */
@JsExport
interface OrganizationRefGetResultDTO: Event {
    /**
     * The organization ref matching the given id, or null if it does not exist.
     */
    val item: OrganizationRefDTO?
}
