package io.komune.im.f2.privilege.domain.role.query

import io.komune.im.f2.privilege.domain.role.model.RoleDTO
import kotlin.js.JsExport
import kotlin.js.JsName

/**
 * @d2 result
 * @parent [RoleGetFunction]
 */
@JsExport
@JsName("RoleGetResultDTO")
interface RoleGetResultDTO {
    /**
     * Role matching the given identifier, or null if not found.
     */
    val item: RoleDTO?
}
