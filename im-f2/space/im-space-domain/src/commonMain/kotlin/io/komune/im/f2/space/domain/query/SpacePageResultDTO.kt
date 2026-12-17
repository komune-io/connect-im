package io.komune.im.f2.space.domain.query

import f2.dsl.cqrs.page.PageDTO
import io.komune.im.f2.space.domain.model.SpaceDTO
import kotlin.js.JsExport
import kotlin.js.JsName

@JsExport
@JsName("SpacePageResultDTO")
interface SpacePageResultDTO: PageDTO<SpaceDTO>
