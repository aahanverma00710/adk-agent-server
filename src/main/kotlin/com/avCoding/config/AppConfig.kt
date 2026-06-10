package com.avCoding.config

import org.slf4j.LoggerFactory
import kotlin.system.exitProcess

data class AppConfig(
    val mongodbUri: String,
    val jwtSecret: String,
    val contentEncryptionKey: String,
    val googleApiKey: String,
) {
    companion object {
        private val log = LoggerFactory.getLogger(AppConfig::class.java)

        fun load(): AppConfig {
            val env = mapOf(
                "MONGODB_URI" to System.getenv("MONGODB_URI"),
                "JWT_SECRET" to System.getenv("JWT_SECRET"),
                "CONTENT_ENCRYPTION_KEY" to System.getenv("CONTENT_ENCRYPTION_KEY"),
                "GOOGLE_API_KEY" to System.getenv("GOOGLE_API_KEY"),
            )

            val missing = env.filterValues { it == null }.keys
            if (missing.isNotEmpty()) {
                log.error("Missing required environment variables: {}", missing.joinToString(", "))
                exitProcess(1)
            }

            return AppConfig(
                mongodbUri = env["MONGODB_URI"]!!,
                jwtSecret = env["JWT_SECRET"]!!,
                contentEncryptionKey = env["CONTENT_ENCRYPTION_KEY"]!!,
                googleApiKey = env["GOOGLE_API_KEY"]!!,
            )
        }
    }
}
