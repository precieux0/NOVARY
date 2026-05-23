package com.rork.novary.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Message(
    val id: String = "",
    @SerialName("conversation_id")
    val conversationId: String = "",
    @SerialName("sender_id")
    val senderId: String = "",
    val content: String = "",
    val type: String = "text",
    @SerialName("file_url")
    val fileUrl: String? = null,
    @SerialName("is_read")
    val isRead: Boolean = false,
    @SerialName("created_at")
    val createdAt: String = "",
    val sender: User? = null
)

@Serializable
data class Conversation(
    val id: String = "",
    @SerialName("participant_1_id")
    val participant1Id: String = "",
    @SerialName("participant_2_id")
    val participant2Id: String = "",
    @SerialName("last_message")
    val lastMessage: Message? = null,
    @SerialName("unread_count")
    val unreadCount: Int = 0,
    @SerialName("created_at")
    val createdAt: String = "",
    @SerialName("updated_at")
    val updatedAt: String = "",
    val otherParticipant: User? = null
)
