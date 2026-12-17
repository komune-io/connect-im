package io.komune.im.f2.organization.domain.model

import kotlinx.serialization.Serializable

/**
 * @d2 model
 * @parent [io.komune.im.f2.organization.domain.D2OrganizationPage]
 * @order 40
 */
@Serializable
enum class OrganizationStatus {
    /** Organization is waiting for validation to be able to use the platform. */
    PENDING,
    /** Organization has been validated and can use features of the platform. */
    VALIDATED,
    /** Organization has been rejected. */
    REJECTED
}
