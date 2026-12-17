package io.komune.im.f2.user.domain.query

import io.komune.im.commons.model.UserId
import kotlin.js.JsExport
import kotlinx.serialization.Serializable

/**
 * @d2 inherit
 */
@JsExport
@Serializable
data class UserGetQuery(
    override val id: UserId
): UserGetQueryDTO
