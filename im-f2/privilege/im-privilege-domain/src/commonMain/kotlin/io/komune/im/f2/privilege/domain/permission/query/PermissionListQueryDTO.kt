package io.komune.im.f2.privilege.domain.permission.query

import f2.dsl.fnc.F2Function
import kotlin.js.JsExport
import kotlin.js.JsName

/**
 * Get a list of permissions.
 * @d2 function
 * @parent [io.komune.im.f2.privilege.domain.D2PermissionPage]
 * @order 20
 */
typealias PermissionListFunction = F2Function<PermissionListQuery, PermissionListResult>

/**
 * @d2 query
 * @parent [PermissionListFunction]
 */
@JsExport
@JsName("PermissionListQueryDTO")
interface PermissionListQueryDTO
