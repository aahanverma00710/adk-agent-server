package com.avCoding.models.documents

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class AgentDoc(
    @SerialName("_id") val id: String,
    val name: String,
    val description: String,
    val model: String,
    val enabled: Boolean,
)
