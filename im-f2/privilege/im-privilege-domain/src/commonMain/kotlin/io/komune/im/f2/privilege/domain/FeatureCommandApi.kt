package io.komune.im.f2.privilege.domain

import io.komune.im.f2.privilege.domain.feature.command.FeatureDefineFunction

interface FeatureCommandApi {
    /** Create or update a feature. */
    fun featureDefine(): FeatureDefineFunction
}
