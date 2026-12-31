package cat.iundarigun.boaleitura.infrastructure.rest.client.spec

import cat.iundarigun.boaleitura.infrastructure.rest.client.dto.googleapi.GoogleApiResponse
import org.slf4j.LoggerFactory
import org.springframework.http.MediaType
import org.springframework.resilience.annotation.Retryable
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.service.annotation.HttpExchange

interface GoogleApiClient {
    @Retryable(
        includes = [Exception::class],
        maxRetries = 3,
        delay = 512,
        multiplier = 2.0,
        maxDelay = 16000,
    )
    @HttpExchange(
        method = "GET",
        value = "books/v1/volumes",
        accept = [MediaType.APPLICATION_JSON_VALUE],
        contentType = MediaType.APPLICATION_JSON_VALUE
    )
    fun searchBy(@RequestParam("q") text: String): GoogleApiResponse

    @Retryable(
        includes = [Exception::class],
        maxRetries = 3,
        delay = 512,
        multiplier = 2.0,
        maxDelay = 16000,
    )
    fun searchByIsbn(isbn: String): GoogleApiResponse {
        return searchBy("isbn:$isbn")
    }

    @Retryable(
        includes = [Exception::class],
        maxRetries = 3,
        delay = 512,
        multiplier = 2.0,
        maxDelay = 16000,

    )
    fun searchByTitle(title: String): GoogleApiResponse {
        return searchBy("intitle:$title")
    }

    companion object {
        val logger = LoggerFactory.getLogger(GoogleApiClient::class.java)
    }
}