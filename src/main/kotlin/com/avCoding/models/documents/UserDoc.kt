package com.avCoding.models.documents

import kotlinx.serialization.Contextual
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import org.bson.types.ObjectId

@Serializable
data class UserDoc(
    @SerialName("_id") @Contextual val id: ObjectId = ObjectId(),
    val email: String,
    val passwordHash: String,
    val createdAt: Long = System.currentTimeMillis(),
)
