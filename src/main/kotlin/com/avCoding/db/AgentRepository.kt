package com.avCoding.db

import com.avCoding.models.documents.AgentDoc
import com.mongodb.kotlin.client.coroutine.MongoCollection
import com.mongodb.kotlin.client.coroutine.MongoDatabase

class AgentRepository(db: MongoDatabase) {
    private val collection: MongoCollection<AgentDoc> = db.getCollection("agents")
    // TODO: add query methods in phase 2
}
