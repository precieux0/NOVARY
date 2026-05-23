package com.rork.novary.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class User(
    val id: String = "",
    val email: String = "",
    @SerialName("full_name")
    val fullName: String = "",
    @SerialName("avatar_url")
    val avatarUrl: String? = null,
    val bio: String = "",
    val headline: String = "",
    val location: String = "",
    @SerialName("is_freelance")
    val isFreelance: Boolean = false,
    @SerialName("is_available")
    val isAvailable: Boolean = false,
    val skills: List<String> = emptyList(),
    val role: String = "user",
    val level: Int = 1,
    val badges: List<String> = emptyList(),
    @SerialName("social_links")
    val socialLinks: SocialLinks = SocialLinks(),
    @SerialName("created_at")
    val createdAt: String = "",
    @SerialName("updated_at")
    val updatedAt: String = ""
)

@Serializable
data class SocialLinks(
    val github: String = "",
    val linkedin: String = "",
    val twitter: String = "",
    val website: String = "",
    val portfolio: String = ""
)

@Serializable
data class UserProfile(
    val id: String = "",
    @SerialName("user_id")
    val userId: String = "",
    val experiences: List<Experience> = emptyList(),
    val projects: List<Project> = emptyList(),
    val education: List<Education> = emptyList(),
    val portfolio: List<PortfolioItem> = emptyList()
)

@Serializable
data class Experience(
    val id: String = "",
    val title: String = "",
    val company: String = "",
    val location: String = "",
    val description: String = "",
    @SerialName("start_date")
    val startDate: String = "",
    @SerialName("end_date")
    val endDate: String? = null,
    @SerialName("is_current")
    val isCurrent: Boolean = false
)

@Serializable
data class Project(
    val id: String = "",
    val title: String = "",
    val description: String = "",
    val url: String = "",
    val imageUrl: String? = null,
    val technologies: List<String> = emptyList()
)

@Serializable
data class Education(
    val id: String = "",
    val school: String = "",
    val degree: String = "",
    val field: String = "",
    @SerialName("start_date")
    val startDate: String = "",
    @SerialName("end_date")
    val endDate: String? = null
)

@Serializable
data class PortfolioItem(
    val id: String = "",
    val title: String = "",
    val description: String = "",
    val imageUrl: String? = null,
    val link: String = "",
    val category: String = ""
)
