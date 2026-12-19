package io.komune.im.commons.exception

import kotlin.coroutines.ExperimentalStdlibCoroutineSupportApi
import kotlin.coroutines.debug.StackTraceRecoverable

// The `error` field keeps the coroutine stack trace recovery from copying it through a constructor,
// so the copy is explicit, with the original as its cause.
@OptIn(ExperimentalStdlibCoroutineSupportApi::class)
class IMException(
    val error: IMError,
    val from: Throwable? = null
): Exception(error.description, from), StackTraceRecoverable<IMException> {
    override fun copyForStackTraceRecovery(): IMException = IMException(error, this)
}

fun IMError.asException(from: Throwable? = null): IMException = IMException(this, from)
