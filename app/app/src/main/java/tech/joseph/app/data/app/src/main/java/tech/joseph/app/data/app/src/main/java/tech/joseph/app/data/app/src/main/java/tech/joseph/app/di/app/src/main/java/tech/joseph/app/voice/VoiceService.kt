package tech.joseph.app.voice

interface VoiceService {
    suspend fun transcribe(): String
    suspend fun speak(text: String)
    fun startWakeWord()
    fun stopWakeWord()
}
