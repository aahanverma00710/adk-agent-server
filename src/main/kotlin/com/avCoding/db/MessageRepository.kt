package com.avCoding.db

import com.avCoding.models.documents.MessageDoc
import com.mongodb.kotlin.client.coroutine.MongoCollection
import com.mongodb.kotlin.client.coroutine.MongoDatabase

class MessageRepository(db: MongoDatabase) {
    private val collection: MongoCollection<MessageDoc> = db.getCollection("messages")
    // TODO: add insert/query methods in phase 2
}
