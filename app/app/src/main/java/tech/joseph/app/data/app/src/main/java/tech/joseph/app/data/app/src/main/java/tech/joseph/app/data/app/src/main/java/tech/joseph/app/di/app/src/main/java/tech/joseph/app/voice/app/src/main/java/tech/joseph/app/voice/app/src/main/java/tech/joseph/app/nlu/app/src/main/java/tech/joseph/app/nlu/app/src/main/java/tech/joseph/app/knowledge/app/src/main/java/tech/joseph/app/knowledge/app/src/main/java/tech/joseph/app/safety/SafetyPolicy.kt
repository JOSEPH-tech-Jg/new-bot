package tech.joseph.app.safety

object SafetyPolicy {
    fun checkRedFlags(text: String): List<String> {
        val flags = mutableListOf<String>()
        val low = text.lowercase()
        if (listOf("chest pain","shortness of breath","cant breathe","difficulty breathing").any{ low.contains(it) }) flags.add("cardiac_respiratory")
        if (listOf("cant move","weak on one side","slurred","face droop").any{ low.contains(it) }) flags.add("stroke")
        if (listOf("suicide","kill myself","i want to die").any{ low.contains(it) }) flags.add("suicidal")
        return flags
    }
}
