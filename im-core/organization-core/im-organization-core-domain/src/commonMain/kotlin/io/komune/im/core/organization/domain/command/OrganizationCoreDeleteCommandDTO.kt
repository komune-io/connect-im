package io.komune.im.core.organization.domain.command

import f2.dsl.cqrs.Command
import io.komune.im.commons.model.OrganizationId
import kotlin.js.JsExport

/**
 * @d2 command
 */
@JsExport
interface OrganizationCoreDeleteCommandDTO: Command {
    /**
     * Id of the organization to delete.
     */
    val id: OrganizationId
}
