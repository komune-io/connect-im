package io.komune.im.commons.model

import kotlin.js.JsExport
import kotlinx.serialization.Serializable

@JsExport
@Serializable
data class Address(
    override val street: String,
    override val postalCode: String,
    override val city: String
): AddressDTO
