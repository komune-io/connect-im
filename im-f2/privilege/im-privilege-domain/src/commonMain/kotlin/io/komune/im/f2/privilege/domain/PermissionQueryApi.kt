package io.komune.im.f2.privilege.domain

import io.komune.im.f2.privilege.domain.permission.query.PermissionGetFunction
import io.komune.im.f2.privilege.domain.permission.query.PermissionListFunction

interface PermissionQueryApi {
    /** Get a permission by identifier. */
    fun permissionGet(): PermissionGetFunction
    /** Get a list of permissions. */
    fun permissionList(): PermissionListFunction
}
