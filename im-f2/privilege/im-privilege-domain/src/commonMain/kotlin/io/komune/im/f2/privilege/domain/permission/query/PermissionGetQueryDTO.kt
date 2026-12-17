package io.komune.im.f2.privilege.domain.permission.query

import f2.dsl.fnc.F2Function
import io.komune.im.commons.model.PermissionIdentifier
import kotlin.js.JsExport
import kotlin.js.JsName

/**
 * Get a permission by identifier.
 * @d2 function
 * @parent [io.komune.im.f2.privilege.domain.D2PermissionPage]
 * @order 10
 */
typealias PermissionGetFunction = F2Function<PermissionGetQuery, PermissionGetResult>

/**
 * @d2 query
 * @parent [PermissionGetFunction]
 */
@JsExport
@JsName("PermissionGetQueryDTO")
interface PermissionGetQueryDTO {
    /**
     * Identifier of the permission to get.
     * @example [io.komune.im.f2.privilege.domain.permission.model.Permission.identifier]
     */
    val identifier: PermissionIdentifier
}
