package tech.joseph.app.nlu

data class NluResult(val intent: String, val entities: Map<String, String>, val risk: Float?, val emotion: String?)

interface NluEngine {
    suspend fun parse(input: String, context: Any?): NluResult
}
