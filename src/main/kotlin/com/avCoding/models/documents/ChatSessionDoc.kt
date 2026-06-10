package com.avCoding.models.documents

import kotlinx.serialization.Contextual
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import org.bson.types.ObjectId

@Serializable
data class ChatSessionDoc(
    @SerialName("_id") @Contextual val id: ObjectId = ObjectId(),
    @Contextual val userId: ObjectId,
    val agentId: String,
    val title: String,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis(),
)
