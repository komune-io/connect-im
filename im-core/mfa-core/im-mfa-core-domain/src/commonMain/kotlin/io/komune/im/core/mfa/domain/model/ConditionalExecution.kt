package io.komune.im.core.mfa.domain.model

class ConditionalExecution : Execution() {
    fun config(vararg pairs: Pair<String, String>) {
        this.config = pairs.toMap()
    }
}
