package io.komune.im.core.user.domain.command

import io.komune.im.commons.model.UserId

data class UserCoreRemovedCredentialsEvent(
    val id: UserId
)
