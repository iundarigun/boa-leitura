package cat.iundarigun.boaleitura.infrastructure.rest.client.spec

import cat.iundarigun.boaleitura.infrastructure.rest.client.dto.openlibrary.BookResponse
import cat.iundarigun.boaleitura.infrastructure.rest.client.dto.openlibrary.SearchResponse
import org.slf4j.LoggerFactory
import org.springframework.http.MediaType
import org.springframework.resilience.annotation.Retryable
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.service.annotation.HttpExchange

interface OpenLibraryClient {
    @Retryable(
        includes = [Exception::class],
        maxRetries = 3,
        delay = 512,
        multiplier = 2.0,
        maxDelay = 16000,
    )
    @HttpExchange(
        method = "GET",
        value = "api/books",
        accept = [MediaType.APPLICATION_JSON_VALUE],
        contentType = MediaType.APPLICATION_JSON_VALUE
    )
    fun searchByKey(
        @RequestParam("bibkeys") key: String,
        @RequestParam("format") format: String = "json",
        @RequestParam("jscmd") jscmd: String = "data"
    ): Map<String, BookResponse>

    @Retryable(
        includes = [Exception::class],
        maxRetries = 3,
        delay = 512,
        multiplier = 2.0,
        maxDelay = 16000,
    )
    @HttpExchange(
        method = "GET",
        value = "search.json",
        accept = [MediaType.APPLICATION_JSON_VALUE],
        contentType = MediaType.APPLICATION_JSON_VALUE
    )
    fun searchByTitle(@RequestParam("title") title: String): SearchResponse

    companion object {
        val logger = LoggerFactory.getLogger(GoogleApiClient::class.java)
    }
}