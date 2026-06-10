package com.avCoding.db

import com.avCoding.models.documents.UserDoc
import com.mongodb.kotlin.client.coroutine.MongoCollection
import com.mongodb.kotlin.client.coroutine.MongoDatabase

class UserRepository(db: MongoDatabase) {
    private val collection: MongoCollection<UserDoc> = db.getCollection("users")
    // TODO: add query/insert/update methods in phase 2
}
