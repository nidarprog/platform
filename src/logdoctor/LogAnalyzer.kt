package logdoctor

class LogAnalyzer {

    fun findErrors(logs: List<String>): List<String> {
        return logs.filter {
            it.contains("ERROR", ignoreCase = true)
        }
    }

    fun findWarnings(logs: List<String>): List<String> {
        return logs.filter {
            it.contains("WARNING", ignoreCase = true)
        }
    }
}
