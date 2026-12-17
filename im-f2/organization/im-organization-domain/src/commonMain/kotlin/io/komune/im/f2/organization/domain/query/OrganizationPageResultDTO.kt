package io.komune.im.f2.organization.domain.query

import f2.dsl.cqrs.page.PageDTO
import io.komune.im.f2.organization.domain.model.OrganizationDTO
import kotlin.js.JsExport

/**
 * @d2 result
 * @parent [OrganizationPageFunction]
 */
@JsExport
interface OrganizationPageResultDTO: PageDTO<OrganizationDTO> {
    /**
     * List of organizations satisfying the requesting filters.
     * The size of the list is lesser or equal than the requested size.
     */
    override val items: List<OrganizationDTO>

    /**
     * The total amount of organization satisfying the requesting filters.
     * @example 38
     */
    override val total: Int
}
