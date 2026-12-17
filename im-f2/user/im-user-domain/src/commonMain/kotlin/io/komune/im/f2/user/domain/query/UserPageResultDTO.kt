package io.komune.im.f2.user.domain.query

import f2.dsl.cqrs.page.PageDTO
import io.komune.im.f2.user.domain.model.UserDTO
import kotlin.js.JsExport
import kotlin.js.JsName

/**
 * @d2 result
 * @parent [UserPageFunction]
 */
@JsExport
@JsName("UserPageResultDTO")
interface UserPageResultDTO: PageDTO<UserDTO> {
    /**
     * Users matching the filters.
     */
    override val items: List<UserDTO>

    /**
     * Total count of users matching the filters.
     */
    override val total: Int
}
