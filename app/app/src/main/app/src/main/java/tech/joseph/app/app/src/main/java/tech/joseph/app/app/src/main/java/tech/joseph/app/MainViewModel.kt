package tech.joseph.app

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import tech.joseph.app.data.ConversationTurn
import tech.joseph.app.nlu.NluEngine
import tech.joseph.app.voice.VoiceService
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val voiceService: VoiceService,
    private val nluEngine: NluEngine,
) : ViewModel() {

    private val _conversation = MutableStateFlow<List<ConversationTurn>>(emptyList())
    val conversation: StateFlow<List<ConversationTurn>> = _conversation

    private val _isListening = MutableStateFlow(false)
    val isListening: StateFlow<Boolean> = _isListening

    init {
        // Optionally start wakeword detector for background listening (not implemented in prototype)
        voiceService.startWakeWord()
    }

    fun onMicPressed() {
        viewModelScope.launch {
            _isListening.value = true
            val text = try {
                voiceService.transcribe()
            } catch (e: Exception) {
                e.printStackTrace()
                ""
            }
            _isListening.value = false
            if (text.isNotBlank()) {
                addTurn("user", text)
                handleUserText(text)
            }
        }
    }

    fun onEmergencyPressed() {
        viewModelScope.launch {
            val text = "I need emergency help"
            addTurn("user", text)
            val resp = "If you are experiencing an emergency, call local emergency services now."
            addTurn("assistant", resp)
            voiceService.speak(resp)
        }
    }

    private fun addTurn(role: String, text: String) {
        _conversation.update { it + ConversationTurn(System.currentTimeMillis(), role, text, "general") }
    }

    private suspend fun handleUserText(text: String) {
        val flags = tech.joseph.app.safety.SafetyPolicy.checkRedFlags(text)
        if (flags.isNotEmpty()) {
            val resp = buildString {
                append("I detected possible emergency signs: ${flags.joinToString()}.")
                append(" If this is happening now, please contact emergency services.")
            }
            addTurn("assistant", resp)
            voiceService.speak(resp)
            return
        }

        val nluResult = nluEngine.parse(text, null)

        val response = when (nluResult.intent) {
            "therapeutic" -> "I hear you. Would you like to try a short breathing exercise?"
            "report_symptom" -> "Thanks for telling me. Can you rate the severity 1 to 10 and tell me when it started?"
            "suicidal_ideation" -> "I'm really sorry you're feeling this way. If you're in immediate danger, please call emergency services. Would you like resources for help now?"
            else -> "Tell me more about how you're feeling or what symptoms you have."
        }

        addTurn("assistant", response)
        voiceService.speak(response)
    }
}
