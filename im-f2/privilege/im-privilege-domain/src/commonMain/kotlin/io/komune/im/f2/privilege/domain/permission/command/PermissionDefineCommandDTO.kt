package io.komune.im.f2.privilege.domain.permission.command

import f2.dsl.fnc.F2Function
import io.komune.im.commons.model.FeatureIdentifier
import io.komune.im.commons.model.PermissionIdentifier
import kotlin.js.JsExport

/**
 * Create or update a permission.
 * @d2 function
 * @parent [io.komune.im.f2.privilege.domain.D2PermissionPage]
 * @order 10
 */
typealias PermissionDefineFunction = F2Function<PermissionDefineCommand, PermissionDefinedEvent>

/**
 * @d2 command
 * @parent [PermissionDefineFunction]
 */
@JsExport
interface PermissionDefineCommandDTO {
    /**
     * @ref [io.komune.im.f2.privilege.domain.permission.model.Permission.identifier]
     */
    val identifier: PermissionIdentifier

    /**
     * @ref [io.komune.im.f2.privilege.domain.permission.model.Permission.description]
     */
    val description: String

    /**
     * @ref [io.komune.im.f2.privilege.domain.permission.model.Permission.features]
     */
    val features: List<List<FeatureIdentifier>>?
}
