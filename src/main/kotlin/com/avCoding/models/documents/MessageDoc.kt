package com.avCoding.models.documents

import kotlinx.serialization.Contextual
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import org.bson.types.ObjectId

@Serializable
data class MessageDoc(
    @SerialName("_id") @Contextual val id: ObjectId = ObjectId(),
    @Contextual val sessionId: ObjectId,
    val role: String,
    val contentEncrypted: String,
    val createdAt: Long = System.currentTimeMillis(),
)
