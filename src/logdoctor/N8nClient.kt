package logdoctor

import java.net.URI
import java.net.http.HttpClient
import java.net.http.HttpRequest
import java.net.http.HttpResponse
import java.time.Duration

class N8nClient {

    private val webhookUrl =
        "http://127.0.0.1:5678/webhook/logdoctor"

    private val client = HttpClient.newBuilder()
        .version(HttpClient.Version.HTTP_1_1)
        .connectTimeout(Duration.ofSeconds(10))
        .build()

    fun analyzeLogs(
        errors: List<String>,
        warnings: List<String>
    ): String {

        val json = """
            {
                "errors": ${toJsonArray(errors)},
                "warnings": ${toJsonArray(warnings)}
            }
        """.trimIndent()

        val request = HttpRequest.newBuilder()
            .uri(URI.create(webhookUrl))
            .header("Content-Type", "application/json")
            .header("Accept", "application/json")
            .timeout(Duration.ofMinutes(5))
            .POST(HttpRequest.BodyPublishers.ofString(json))
            .build()

        println("Connecting to: $webhookUrl")

        val response = client.send(
            request,
            HttpResponse.BodyHandlers.ofString()
        )

        println("HTTP status: ${response.statusCode()}")

        if (response.statusCode() !in 200..299) {
            error(
                "HTTP error: ${response.statusCode()}\n" +
                        response.body()
            )
        }

        return response.body()
    }

    private fun toJsonArray(items: List<String>): String {
        return items.joinToString(
            prefix = "[",
            postfix = "]"
        ) { item ->
            val escaped = buildString {
                for (char in item) {
                    append(
                        when (char) {
                            '\\' -> "\\\\"
                            '"' -> "\\\""
                            '\n' -> "\\n"
                            '\r' -> "\\r"
                            '\t' -> "\\t"
                            else -> if (char.code < 32)
                                "\\u%04x".format(char.code)
                            else char.toString()
                        }
                    )
                }
            }
            "\"$escaped\""
        }
    }
}