package io.komune.im.core.mfa.domain.model

class SubFlow(val alias: String): FlowObject {
    var type: FlowType = FlowType.BASIC_FLOW
    private var providerOrNull: AuthenticationProvider? = null
    var provider: AuthenticationProvider
        get() = checkNotNull(providerOrNull) { "provider has not been set" }
        set(value) {
            providerOrNull = value
        }
    var description: String? = null
    var requirement: Requirement = Requirement.ALTERNATIVE
    val subObjects = arrayListOf<FlowObject>()

    fun execution(block: Execution.() -> Unit) {
        subObjects.add(Execution().apply(block))
    }

    fun conditional(block: ConditionalExecution.() -> Unit) {
        val conditional = ConditionalExecution().apply(block)
        subObjects.add(conditional)
    }

    fun conditionalLoa(block: ConditionalLoa.() -> Unit) {
        val conditionalLoa = ConditionalLoa().apply(block)
        subObjects.add(conditionalLoa)
    }

    @Suppress("MemberNameEqualsClassName")
    fun subFlow(alias: String, block: SubFlow.() -> Unit) {
        val subFlow = SubFlow(alias).apply(block)
        subObjects.add(subFlow)
    }

}
