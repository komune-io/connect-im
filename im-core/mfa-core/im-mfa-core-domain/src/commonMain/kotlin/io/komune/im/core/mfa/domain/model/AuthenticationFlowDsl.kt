package io.komune.im.core.mfa.domain.model

class AuthenticationFlowDsl(val alias: String) {
    var description: String? = null
    var type: FlowType = FlowType.BASIC_FLOW
    var isBuiltIn: Boolean = false
    var isTopLevel: Boolean = true
    val subObjects = arrayListOf<FlowObject>()

    fun execution(block: Execution.() -> Unit) {
        subObjects.add(Execution().apply(block))
    }

    fun subFlow(alias: String, block: SubFlow.() -> Unit) {
        val subFlow = SubFlow(alias).apply(block)
        subObjects.add(subFlow)
    }
}

fun authenticationFlow(alias: String, block: AuthenticationFlowDsl.() -> Unit): AuthenticationFlowDsl =
    AuthenticationFlowDsl(alias).apply(block)
