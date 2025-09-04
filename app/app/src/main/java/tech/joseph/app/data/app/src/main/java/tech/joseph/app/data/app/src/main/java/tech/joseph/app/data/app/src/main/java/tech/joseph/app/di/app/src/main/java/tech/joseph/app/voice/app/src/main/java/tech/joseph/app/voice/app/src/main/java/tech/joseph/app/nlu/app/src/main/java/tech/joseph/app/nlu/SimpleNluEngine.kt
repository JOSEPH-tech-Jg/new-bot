package tech.joseph.app.nlu

import javax.inject.Inject

class SimpleNluEngine @Inject constructor(): NluEngine {
    override suspend fun parse(input: String, context: Any?): NluResult {
        val low = input.lowercase()
        val emotion = when {
            listOf("sad","depressed","anxious","panicky","panic","scared").any { low.contains(it) } -> "distressed"
            else -> "neutral"
        }
        val intent = when {
            low.contains("panic") || low.contains("anxious") || low.contains("depressed") -> "therapeutic"
            low.contains("pain") || low.contains("headache") || low.contains("fever") || low.contains("cough") -> "report_symptom"
            listOf("suicide","kill myself","i want to die").any { low.contains(it) } -> "suicidal_ideation"
            else -> "report_symptom"
        }
        val entities = mutableMapOf<String,String>()
        Regex("(\\d{1,2}) ?/ ?10").find(low)?.groups?.get(1)?.value?.let { entities["severity"] = it }
        Regex("(\\d+)(?: days| day| hrs| hours| hour)").find(low)?.groups?.get(1)?.value?.let { entities["duration"] = it }
        return NluResult(intent, entities, if (intent=="suicidal_ideation") 0.99f else 0.01f, emotion)
    }
}
