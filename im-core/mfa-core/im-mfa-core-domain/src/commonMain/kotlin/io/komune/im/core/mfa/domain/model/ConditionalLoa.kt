package io.komune.im.core.mfa.domain.model

class ConditionalLoa : Execution() {
    var loaConditionLevel: Int = 0
    var loaMaxAge: Int = 0

    override var config: Map<String, String>?
        get() = buildConfig()
        set(_) {}

    init {
        provider = AuthenticationProvider.CONDITIONAL_LEVEL_OF_AUTHENTICATION
    }

    fun buildConfig(): Map<String, String> {
        return mapOf(
            "loa-condition-level" to loaConditionLevel.toString(),
            "loa-max-age" to loaMaxAge.toString()
        )
    }
}
