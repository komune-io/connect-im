package io.komune.im.f2.organization.domain.command

import f2.dsl.cqrs.Event
import io.komune.im.commons.model.OrganizationId
import kotlin.js.JsExport
import kotlin.js.JsName

@JsExport
@JsName("OrganizationDisabledEventDTO")
interface OrganizationDisabledEventDTO: Event {
    val id: OrganizationId
    val userIds: List<String>
}
