package io.komune.im.f2.organization.domain.model

import kotlin.js.JsExport

@JsExport
object OrganizationStatusValues {
    fun pending() = OrganizationStatus.PENDING.name
    fun validated() = OrganizationStatus.VALIDATED.name
    fun rejected() = OrganizationStatus.REJECTED.name
}
