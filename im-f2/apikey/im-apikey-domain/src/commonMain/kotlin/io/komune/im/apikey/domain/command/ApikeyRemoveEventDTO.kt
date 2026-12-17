package io.komune.im.apikey.domain.command

import f2.dsl.cqrs.Event
import io.komune.im.apikey.domain.model.ApiKeyId
import io.komune.im.commons.model.OrganizationId
import kotlin.js.JsExport
import kotlin.js.JsName

@JsExport
@JsName("ApikeyRemoveEventDTO")
interface ApikeyRemoveEventDTO: Event {
    val id: ApiKeyId
    val organizationId: OrganizationId
}
