package io.komune.im.commons.utils

/** A configuration file that is missing or cannot be read: retrying cannot fix it. */
class ConfigurationException(message: String, cause: Throwable? = null) : IllegalStateException(message, cause)
