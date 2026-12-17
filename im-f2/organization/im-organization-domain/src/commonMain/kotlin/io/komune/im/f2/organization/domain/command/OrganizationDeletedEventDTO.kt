package io.komune.im.f2.organization.domain.command

import io.komune.im.core.organization.domain.command.OrganizationCoreDeletedEventDTO
import kotlin.js.JsExport

/**
 * Event sent when an organization has been deleted.
 */
@JsExport
interface OrganizationDeletedEventDTO: OrganizationCoreDeletedEventDTO
