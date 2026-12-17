package io.komune.im.f2.privilege.domain.permission.query

import io.komune.im.f2.privilege.domain.permission.model.PermissionDTO
import kotlin.js.JsExport
import kotlin.js.JsName

/**
 * @d2 result
 * @parent [PermissionGetFunction]
 */
@JsExport
@JsName("PermissionGetResultDTO")
interface PermissionGetResultDTO {
    /**
     * Permission matching the given identifier, or null if not found.
     */
    val item: PermissionDTO?
}
