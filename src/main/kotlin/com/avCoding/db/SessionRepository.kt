package com.avCoding.db

import com.avCoding.models.documents.ChatSessionDoc
import com.mongodb.kotlin.client.coroutine.MongoCollection
import com.mongodb.kotlin.client.coroutine.MongoDatabase

class SessionRepository(db: MongoDatabase) {
    private val collection: MongoCollection<ChatSessionDoc> = db.getCollection("chat_sessions")
    // TODO: add CRUD methods in phase 2
}
