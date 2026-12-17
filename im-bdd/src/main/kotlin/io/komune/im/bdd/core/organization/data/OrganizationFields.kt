package io.komune.im.bdd.core.organization.data

import io.komune.im.commons.model.Address
import io.komune.im.commons.model.OrganizationId

/** The fields an organization assertion compares. */
data class OrganizationFields(
    val id: OrganizationId,
    val siret: String?,
    val name: String,
    val description: String?,
    val address: Address?,
    val website: String?,
    val attributes: Map<String, String>,
    val roles: List<String>?,
    val isEnabled: Boolean,
    val creationDate: Long,
    val status: String?,
)
