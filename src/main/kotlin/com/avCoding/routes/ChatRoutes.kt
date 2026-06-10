package com.avCoding.routes

import com.avCoding.db.MessageRepository
import com.avCoding.db.SessionRepository
import io.ktor.server.routing.*

fun Route.chatRoutes(sessionRepo: SessionRepository, messageRepo: MessageRepository) {
    // TODO: implement in phase 2 (require auth-jwt)
    // POST /sessions/{id}/messages — send message, call AdkAgentService, persist encrypted exchange
    // GET  /sessions/{id}/messages — list decrypted message history for session
}
