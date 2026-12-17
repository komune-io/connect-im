package io.komune.im.f2.user.domain.query

import io.komune.im.f2.user.domain.model.User
import kotlin.js.JsExport
import kotlinx.serialization.Serializable

/**
 * @d2 inherit
 */
@JsExport
@Serializable
data class UserGetByEmailResult(
    override val item: User?
): UserGetByEmailResultDTO
