package io.komune.im.f2.privilege.domain

import io.komune.im.f2.privilege.domain.role.query.RoleGetFunction
import io.komune.im.f2.privilege.domain.role.query.RoleListFunction

interface RoleQueryApi {
    /** Get a role by identifier. */
    fun roleGet(): RoleGetFunction
    /** Get a list of roles. */
    fun roleList(): RoleListFunction
}
