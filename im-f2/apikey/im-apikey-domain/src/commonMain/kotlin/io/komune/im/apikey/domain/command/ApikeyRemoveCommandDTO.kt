package io.komune.im.apikey.domain.command

import f2.dsl.cqrs.Command
import f2.dsl.fnc.F2Function
import io.komune.im.apikey.domain.model.ApiKeyId
import kotlin.js.JsExport
import kotlin.js.JsName

/**
 * Create an API key for an apikey.
 * @d2 function
 * @parent [io.komune.im.apikey.domain.D2ApiKeyPage]
 * @order 60
 */
typealias ApikeyRemoveFunction = F2Function<ApikeyRemoveCommand, ApikeyRemoveEvent>

@JsExport
@JsName("ApikeyRemoveCommandDTO")
interface ApikeyRemoveCommandDTO: Command {
    val id: ApiKeyId
}
