package com.avCoding.db

import com.avCoding.config.AppConfig
import com.mongodb.client.model.IndexOptions
import com.mongodb.client.model.Indexes
import com.mongodb.kotlin.client.coroutine.MongoClient
import com.mongodb.kotlin.client.coroutine.MongoDatabase
import org.bson.Document
import org.slf4j.LoggerFactory

object MongoFactory {

    private val log = LoggerFactory.getLogger(MongoFactory::class.java)
    private lateinit var client: MongoClient

    fun connect(config: AppConfig): MongoDatabase {
        client = MongoClient.create(config.mongodbUri)
        val db = client.getDatabase("adk_agent")
        log.info("MongoDB client created — database: adk_agent")
        return db
    }

    suspend fun initializeDatabase(db: MongoDatabase) {
        createIndexes(db)
        seedAgents(db)
        log.info("Database initialization complete")
    }

    private suspend fun createIndexes(db: MongoDatabase) {
        db.getCollection<Document>("users")
            .createIndex(Indexes.ascending("email"), IndexOptions().unique(true))
        db.getCollection<Document>("messages")
            .createIndex(Indexes.ascending("sessionId"))
        db.getCollection<Document>("chat_sessions")
            .createIndex(Indexes.ascending("userId"))
        log.info("Indexes ensured on users.email, messages.sessionId, chat_sessions.userId")
    }

    private suspend fun seedAgents(db: MongoDatabase) {
        val col = db.getCollection<Document>("agents")
        if (col.countDocuments() == 0L) {
            col.insertOne(
                Document(
                    mapOf(
                        "_id" to "general-chat",
                        "name" to "General Chat",
                        "description" to "General purpose conversational agent",
                        "model" to "gemini-2.5-flash",
                        "enabled" to true,
                    )
                )
            )
            log.info("Seeded agents collection — general-chat (gemini-2.5-flash)")
        }
    }

    fun close() {
        if (::client.isInitialized) client.close()
    }
}
