package com.avCoding.routes

import com.avCoding.db.SessionRepository
import io.ktor.server.routing.*

fun Route.sessionRoutes(sessionRepo: SessionRepository) {
    // TODO: implement in phase 2 (require auth-jwt)
    // GET    /sessions      — list sessions for authenticated user
    // POST   /sessions      — create new chat session
    // DELETE /sessions/{id} — delete session and its messages
}
