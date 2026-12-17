package io.komune.im.f2.privilege.domain

import io.komune.im.f2.privilege.domain.permission.command.PermissionDefineFunction

interface PermissionCommandApi {
    /** Create or update a permission. */
    fun permissionDefine(): PermissionDefineFunction
}
