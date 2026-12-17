package io.komune.im.f2.privilege.domain.role.query

import io.komune.im.f2.privilege.domain.role.model.RoleDTO
import kotlin.js.JsExport
import kotlin.js.JsName

/**
 * @d2 result
 * @parent [RoleListFunction]
 */
@JsExport
@JsName("RoleListResultDTO")
interface RoleListResultDTO {
    /**
     * Roles matching the filters.
     */
    val items: List<RoleDTO>
}
