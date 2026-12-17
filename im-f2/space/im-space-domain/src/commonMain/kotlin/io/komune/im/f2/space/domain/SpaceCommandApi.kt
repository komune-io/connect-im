package io.komune.im.f2.space.domain

import io.komune.im.f2.space.domain.command.SpaceDefineFunction
import io.komune.im.f2.space.domain.command.SpaceDeleteFunction

interface SpaceCommandApi {
    /** Create or update a space. */
    fun spaceDefine(): SpaceDefineFunction
    /** Delete a space. */
    fun spaceDelete(): SpaceDeleteFunction
}
