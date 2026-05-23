package com.rork.novary.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Job(
    val id: String = "",
    @SerialName("employer_id")
    val employerId: String = "",
    val title: String = "",
    val description: String = "",
    val requirements: List<String> = emptyList(),
    val skills: List<String> = emptyList(),
    @SerialName("job_type")
    val jobType: String = "freelance",
    val category: String = "",
    val location: String = "",
    @SerialName("is_remote")
    val isRemote: Boolean = true,
    val budget: String = "",
    @SerialName("currency")
    val currency: String = "USD",
    val status: String = "open",
    @SerialName("applications_count")
    val applicationsCount: Int = 0,
    @SerialName("created_at")
    val createdAt: String = "",
    @SerialName("updated_at")
    val updatedAt: String = "",
    val employer: User? = null
)

@Serializable
data class JobApplication(
    val id: String = "",
    @SerialName("job_id")
    val jobId: String = "",
    @SerialName("freelancer_id")
    val freelancerId: String = "",
    val message: String = "",
    val status: String = "pending",
    @SerialName("created_at")
    val createdAt: String = "",
    val freelancer: User? = null
)

@Serializable
data class JobCategory(
    val id: String = "",
    val name: String = "",
    val icon: String = "",
    @SerialName("jobs_count")
    val jobsCount: Int = 0
)
