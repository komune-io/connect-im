package io.komune.im.f2.space.domain

import io.komune.im.f2.space.domain.query.SpaceGetFunction
import io.komune.im.f2.space.domain.query.SpacePageFunction

interface SpaceQueryApi {
    /** Fetch a space by id. */
    fun spaceGet(): SpaceGetFunction
    /** Fetch a page of spaces. */
    fun spacePage(): SpacePageFunction
}
