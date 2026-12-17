package io.komune.im.f2.privilege.domain.feature.command

import f2.dsl.cqrs.Event
import io.komune.im.commons.model.FeatureIdentifier
import kotlin.js.JsExport

/**
 * @d2 event
 * @parent [FeatureDefineFunction]
 */
@JsExport
interface FeatureDefinedEventDTO: Event {
    /**
     * Identifier of the created feature.
     */
    val identifier: FeatureIdentifier
}
