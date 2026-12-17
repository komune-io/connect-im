package io.komune.im.f2.user.domain.query

import kotlin.js.JsExport
import kotlinx.serialization.Serializable

/**
 * @d2 inherit
 */
@JsExport
@Serializable
data class UserExistsByEmailQuery(
    override val email: String
): UserExistsByEmailQueryDTO
