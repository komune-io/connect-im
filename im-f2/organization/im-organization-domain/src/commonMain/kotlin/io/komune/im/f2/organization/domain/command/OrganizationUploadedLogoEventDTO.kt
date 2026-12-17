package io.komune.im.f2.organization.domain.command

import f2.dsl.cqrs.Event
import io.komune.im.commons.model.OrganizationId
import kotlin.js.JsExport
import kotlin.js.JsName

@JsExport
@JsName("OrganizationUploadedLogoEventDTO")
interface OrganizationUploadedLogoEventDTO: Event {
    val id: OrganizationId
    val url: String
}
