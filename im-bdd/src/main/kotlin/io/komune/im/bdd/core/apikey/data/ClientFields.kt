package io.komune.im.bdd.core.apikey.data

import io.komune.im.commons.model.ClientId
import io.komune.im.commons.model.ClientIdentifier

/** The fields a client assertion compares. */
data class ClientFields(
    val id: ClientId,
    val identifier: ClientIdentifier,
    val isPublicClient: Boolean,
    val isDirectAccessGrantsEnabled: Boolean,
    val isServiceAccountsEnabled: Boolean,
    val isStandardFlowEnabled: Boolean,
)
