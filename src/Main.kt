import logdoctor.LogAnalyzer
import logdoctor.N8nClient
import logdoctor.ReportWriter
import java.io.File

fun main() {
    val analyzer = LogAnalyzer()
    val n8nClient = N8nClient()
    val reportWriter = ReportWriter()

    val logs = File("samples/system-log.txt").readLines()

    val errors = analyzer.findErrors(logs)
    val warnings = analyzer.findWarnings(logs)

    println("=== AI LOG DOCTOR ===")
    println("Total logs: ${logs.size}")
    println("Errors: ${errors.size}")
    println("Warnings: ${warnings.size}")

    println("\nSending logs to n8n...")
    println("Waiting for AI analysis...\n")

    try {
        val report = n8nClient.analyzeLogs(errors, warnings)

        require(report.isNotBlank()) {
            "AI report is empty"
        }

        println("=== AI REPORT ===")
        println(report)

        val file = reportWriter.saveReport(report)

        println("\n=== REPORT SAVED ===")
        println(file.absolutePath)

    } catch (e: Exception) {
        System.err.println("Analysis failed: ${e.message}")
        kotlin.system.exitProcess(1)
    }
}
