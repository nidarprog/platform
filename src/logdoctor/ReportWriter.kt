package logdoctor

import java.io.File
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

class ReportWriter {

    fun saveReport(report: String): File {
        val directory = File("reports")
        directory.mkdirs()

        val timestamp = LocalDateTime.now().format(
            DateTimeFormatter.ofPattern("yyyy-MM-dd_HHmmss_SSS")
        )

        val file = File(
            directory,
            "report-$timestamp.md"
        )

        file.writeText(report, Charsets.UTF_8)

        return file
    }
}
