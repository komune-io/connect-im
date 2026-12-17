package io.komune.im.f2.organization.domain.query

import f2.dsl.cqrs.Event
import io.komune.im.f2.organization.domain.model.OrganizationRefDTO
import kotlin.js.JsExport
import kotlin.js.JsName

@JsExport
@JsName("OrganizationRefListResultDTO")
interface OrganizationRefListResultDTO: Event {
    val items: List<OrganizationRefDTO>
}
