package com.avCoding.routes

import io.ktor.server.response.*
import io.ktor.server.routing.*
import kotlinx.serialization.Serializable

@Serializable
private data class HealthResponse(val status: String)

fun Route.healthRoutes() {
    get("/health") {
        call.respond(HealthResponse("ok"))
    }
}
