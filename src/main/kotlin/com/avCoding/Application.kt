package com.avCoding

import com.avCoding.config.AppConfig
import com.avCoding.db.AgentRepository
import com.avCoding.db.MessageRepository
import com.avCoding.db.MongoFactory
import com.avCoding.db.SessionRepository
import com.avCoding.db.UserRepository
import com.avCoding.routes.agentRoutes
import com.avCoding.routes.authRoutes
import com.avCoding.routes.chatRoutes
import com.avCoding.routes.healthRoutes
import com.avCoding.routes.sessionRoutes
import io.ktor.http.*
import io.ktor.serialization.kotlinx.json.*
import io.ktor.server.application.*
import io.ktor.server.plugins.calllogging.*
import io.ktor.server.plugins.contentnegotiation.*
import io.ktor.server.plugins.cors.routing.*
import io.ktor.server.plugins.statuspages.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import kotlinx.coroutines.launch
import org.slf4j.LoggerFactory
import org.slf4j.event.Level

private val appLog = LoggerFactory.getLogger("Application")

fun Application.module() {
    val config = AppConfig.load()

    val db = MongoFactory.connect(config)
    val userRepo = UserRepository(db)
    val agentRepo = AgentRepository(db)
    val sessionRepo = SessionRepository(db)
    val messageRepo = MessageRepository(db)

    launch {
        MongoFactory.initializeDatabase(db)
    }

    monitor.subscribe(ApplicationStopped) {
        MongoFactory.close()
    }

    install(CallLogging) {
        level = Level.INFO
    }

    install(ContentNegotiation) {
        json()
    }

    install(CORS) {
        anyHost() // TODO: restrict to specific localhost origins before production
        allowMethod(HttpMethod.Get)
        allowMethod(HttpMethod.Post)
        allowMethod(HttpMethod.Delete)
        allowHeader(HttpHeaders.Authorization)
        allowHeader(HttpHeaders.ContentType)
    }

    install(StatusPages) {
        exception<Throwable> { call, cause ->
            appLog.error("Unhandled exception", cause)
            call.respondText(
                text = """{"error":"Internal server error"}""",
                contentType = ContentType.Application.Json,
                status = HttpStatusCode.InternalServerError,
            )
        }
    }

    // TODO: install JWT authentication in phase 2 (see security/JwtConfig.kt)

    routing {
        healthRoutes()
        authRoutes()
        agentRoutes(agentRepo)
        sessionRoutes(sessionRepo)
        chatRoutes(sessionRepo, messageRepo)
    }
}
