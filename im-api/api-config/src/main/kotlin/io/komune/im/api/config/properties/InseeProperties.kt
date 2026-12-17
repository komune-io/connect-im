package io.komune.im.api.config.properties

data class InseeProperties(
    val sireneApi: String,
    val token: String
) {
    override fun toString() = "InseeProperties(sireneApi=$sireneApi, token=***)"
}
