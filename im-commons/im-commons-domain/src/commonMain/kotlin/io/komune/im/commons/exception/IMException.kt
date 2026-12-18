package io.komune.im.commons.exception

// The coroutine stack trace recovery cannot copy it (the `error` field), and the fix,
// `kotlin.coroutines.debug.StackTraceRecoverable`, is a JVM-only experimental stdlib API this
// common class cannot implement.
@Suppress("MissingStackTraceRecoverable")
class IMException(
    val error: IMError,
    val from: Throwable? = null
): Exception(error.description, from)

fun IMError.asException(from: Throwable? = null): IMException = IMException(this, from)
