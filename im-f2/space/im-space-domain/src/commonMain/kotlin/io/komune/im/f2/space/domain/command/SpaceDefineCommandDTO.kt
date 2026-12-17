package io.komune.im.f2.space.domain.command

import f2.dsl.cqrs.Command
import f2.dsl.fnc.F2Function
import io.komune.im.commons.model.SpaceIdentifier
import kotlin.js.JsExport

/**
 * Create or update a space.
 * @d2 function
 * @parent [io.komune.im.f2.space.domain.D2SpacePage]
 * @order 10
 */
typealias SpaceDefineFunction = F2Function<SpaceDefineCommand, SpaceDefinedEvent>

/**
 * @d2 command
 * @parent [SpaceDefineFunction]
 */
@JsExport
interface SpaceDefineCommandDTO: Command {
    /**
     * Identifier of the space to create.
     */
    val identifier: SpaceIdentifier

    /**
     * Display name of the space to create.
     */
    val displayName: String?

    /**
     * Name of the theme to use for the space.
     * @example "im"
     */
    val theme: String?

    /**
     * SMTP is a variable that represents the configuration of
     * the Simple Mail Transfer Protocol (SMTP) settings as a map.
     *
     */
    val smtp: Map<String, String>?

    /**
     * List of supported locales.
     * @example [["en", "fr"]]
     */
    val locales: List<String>?
    val settings: SpaceSettingsDTO?
    val mfa: List<String>?

    /**
     * SSL required mode for the space. Valid values: "NONE", "EXTERNAL", "ALL".
     * Defaults to "EXTERNAL" if not specified.
     * @example "EXTERNAL"
     */
    val sslRequired: String?
}
