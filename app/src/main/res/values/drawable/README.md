# Joseph - Android AI Healthcare Companion

Prototype scaffold: wake-word placeholders, ASR via Android SpeechRecognizer, simple on-device NLU, Room DB, Hilt DI.

**NOT** a medical device. Replace stubbed knowledge + models, do clinical review, privacy & security audits before real release.

## Quick start
1. Open in Android Studio (Arctic Fox or later).
2. Build and run on a device (microphone permission required).
3. Tap mic icon, speak symptoms like: "I have a headache 6/10 for two days".

## Next work
- Add Porcupine/Vosk/TFLite for wake-word and offline ASR.
- Replace SimpleNluEngine with on-device NLU (Gemini Nano / TFLite).
- Integrate OpenFDA / DrugBank with caching and rate limits.
- Encrypt DB (SQLCipher) if storing PII.
- Add clinical/legal review.
