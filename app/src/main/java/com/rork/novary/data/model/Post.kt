package com.rork.novary.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Post(
    val id: String = "",
    @SerialName("user_id")
    val userId: String = "",
    val content: String = "",
    val media: List<PostMedia> = emptyList(),
    val hashtags: List<String> = emptyList(),
    @SerialName("likes_count")
    val likesCount: Int = 0,
    @SerialName("comments_count")
    val commentsCount: Int = 0,
    @SerialName("reposts_count")
    val repostsCount: Int = 0,
    @SerialName("is_saved")
    val isSaved: Boolean = false,
    @SerialName("is_liked")
    val isLiked: Boolean = false,
    @SerialName("created_at")
    val createdAt: String = "",
    @SerialName("updated_at")
    val updatedAt: String = "",
    @SerialName("author")
    val author: User? = null
)

@Serializable
data class PostMedia(
    val id: String = "",
    val type: String = "image",
    val url: String = "",
    val thumbnail: String? = null
)

@Serializable
data class Comment(
    val id: String = "",
    @SerialName("post_id")
    val postId: String = "",
    @SerialName("user_id")
    val userId: String = "",
    val content: String = "",
    @SerialName("created_at")
    val createdAt: String = "",
    val author: User? = null
)

@Serializable
data class Like(
    val id: String = "",
    @SerialName("post_id")
    val postId: String = "",
    @SerialName("user_id")
    val userId: String = "",
    @SerialName("created_at")
    val createdAt: String = ""
)
