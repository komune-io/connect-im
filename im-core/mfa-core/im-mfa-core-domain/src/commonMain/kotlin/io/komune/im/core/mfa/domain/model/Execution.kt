package io.komune.im.core.mfa.domain.model

open class Execution: FlowObject {
    private var providerOrNull: AuthenticationProvider? = null
    var provider: AuthenticationProvider
        get() = checkNotNull(providerOrNull) { "provider has not been set" }
        set(value) {
            providerOrNull = value
        }
    var requirement: Requirement = Requirement.REQUIRED
    open var config: Map<String, String>? = null
}
