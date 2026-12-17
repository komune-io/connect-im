package io.komune.im.f2.privilege.domain

import io.komune.im.f2.privilege.domain.feature.query.FeatureGetFunction
import io.komune.im.f2.privilege.domain.feature.query.FeatureListFunction

interface FeatureQueryApi {
    /** Get a feature by identifier. */
    fun featureGet(): FeatureGetFunction
    /** Get a list of features. */
    fun featureList(): FeatureListFunction
}
