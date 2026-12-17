package io.komune.im.f2.privilege.domain.permission.query

import io.komune.im.f2.privilege.domain.permission.model.PermissionDTO
import kotlin.js.JsExport
import kotlin.js.JsName

/**
 * @d2 result
 * @parent [PermissionListFunction]
 */
@JsExport
@JsName("PermissionListResultDTO")
interface PermissionListResultDTO {
    /**
     * Permissions matching the filters.
     */
    val items: List<PermissionDTO>
}
