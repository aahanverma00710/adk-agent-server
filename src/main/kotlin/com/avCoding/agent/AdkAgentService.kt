package com.avCoding.agent

class AdkAgentService(private val googleApiKey: String) {
    // TODO: integrate Google ADK / Gemini API
    // history: alternating (role, content) pairs — "user"/"model"
    suspend fun chat(history: List<Pair<String, String>>, userMessage: String): String {
        TODO("AdkAgentService.chat not yet implemented")
    }
}
