package io.komune.im.f2.organization.lib.service

import f2.client.ktor.http.HttpClientBuilder
import f2.client.ktor.http.httpClientBuilder

open class ClientJvm(
    baseUrl: String,
    httpClientBuilder: HttpClientBuilder = httpClientBuilder(),
    generateBearerToken: suspend () -> String? = { null },
) : Client(
    baseUrl = baseUrl,
    generateBearerToken = generateBearerToken,
    httpClientBuilder = httpClientBuilder
)
