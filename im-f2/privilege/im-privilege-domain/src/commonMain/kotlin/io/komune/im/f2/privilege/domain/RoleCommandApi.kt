package io.komune.im.f2.privilege.domain

import io.komune.im.f2.privilege.domain.role.command.RoleDefineFunction

interface RoleCommandApi {
    /** Create or update a role. */
    fun roleDefine(): RoleDefineFunction
}
