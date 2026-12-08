package io.moderne.docs

import groovy.json.JsonSlurper
import java.io.InputStream
import java.net.URI
import java.net.http.HttpClient
import java.net.http.HttpRequest
import java.net.http.HttpResponse
import java.time.LocalDate
import java.time.ZoneOffset
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter
import java.util.Base64

private val client = HttpClient.newBuilder().followRedirects(HttpClient.Redirect.NORMAL).build()

internal fun httpGet(url: String, headers: Map<String, String> = emptyMap()): HttpResponse<String> =
    client.send(request(url, headers), HttpResponse.BodyHandlers.ofString())

internal fun httpGetStream(url: String, headers: Map<String, String> = emptyMap()): HttpResponse<InputStream> =
    client.send(request(url, headers), HttpResponse.BodyHandlers.ofInputStream())

internal fun httpHead(url: String, headers: Map<String, String> = emptyMap()): HttpResponse<Void> =
    client.send(
        HttpRequest.newBuilder(URI(url)).apply { headers.forEach(::header) }.method("HEAD", HttpRequest.BodyPublishers.noBody()).build(),
        HttpResponse.BodyHandlers.discarding(),
    )

/// The UTC date the file at [url] was last modified, which for a published package is the day it was released.
internal fun httpLastModified(url: String, headers: Map<String, String> = emptyMap()): LocalDate {
    val response = httpHead(url, headers)
    check(response.statusCode() == 200) { "HEAD $url returned ${response.statusCode()}" }
    return lastModified(response)
}

internal fun lastModified(response: HttpResponse<*>): LocalDate {
    val lastModified = response.headers().firstValue("Last-Modified")
        .orElseThrow { IllegalStateException("${response.uri()} has no Last-Modified") }
    return ZonedDateTime.parse(lastModified, DateTimeFormatter.RFC_1123_DATE_TIME).withZoneSameInstant(ZoneOffset.UTC).toLocalDate()
}

private fun request(url: String, headers: Map<String, String>): HttpRequest =
    HttpRequest.newBuilder(URI(url)).apply { headers.forEach(::header) }.build()

internal fun httpGetBody(url: String, headers: Map<String, String> = emptyMap()): String {
    val response = httpGet(url, headers)
    check(response.statusCode() == 200) { "GET $url returned ${response.statusCode()}" }
    return response.body()
}

internal fun httpGetJson(url: String, headers: Map<String, String> = emptyMap()): Any =
    JsonSlurper().parseText(httpGetBody(url, headers))

internal fun basicAuthorization(username: String, password: String) =
    "Basic " + Base64.getEncoder().encodeToString("$username:$password".toByteArray())
