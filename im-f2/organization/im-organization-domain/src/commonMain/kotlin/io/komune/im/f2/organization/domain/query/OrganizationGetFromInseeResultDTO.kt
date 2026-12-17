package io.komune.im.f2.organization.domain.query

import f2.dsl.cqrs.Event
import io.komune.im.f2.organization.domain.model.OrganizationDTO
import kotlin.js.JsExport
import kotlin.js.JsName

@JsExport
@JsName("OrganizationGetFromInseeResultDTO")
interface OrganizationGetFromInseeResultDTO: Event {
    val item: OrganizationDTO?
}
