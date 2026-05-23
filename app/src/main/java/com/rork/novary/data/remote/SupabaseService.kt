package com.rork.novary.data.remote

import com.rork.novary.data.model.*
import com.rork.novary.BuildConfig
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.engine.android.Android
import io.ktor.client.plugins.ClientRequestException
import io.ktor.client.plugins.HttpResponseValidator
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.request.parameter
import io.ktor.client.request.patch
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.statement.HttpResponse
import io.ktor.http.ContentType
import io.ktor.http.HttpStatusCode
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
import kotlinx.serialization.json.putJsonObject

class SupabaseService {

    private val json = Json {
        ignoreUnknownKeys = true
        isLenient = true
    }

    private val client = HttpClient(Android) {
        install(ContentNegotiation) { json(json) }
        defaultRequest {
            url(BuildConfig.SUPABASE_URL)
            header("apikey", BuildConfig.SUPABASE_ANON_KEY)
            header("Authorization", "Bearer ${BuildConfig.SUPABASE_ANON_KEY}")
        }
        HttpResponseValidator {
            validateResponse { response ->
                if (response.status.value >= 400) {
                    val errorBody = response.body<String>()
                    throw Exception("API Error ${response.status.value}: $errorBody")
                }
            }
        }
    }

    private fun authHeaders(token: String) = buildJsonObject {
        put("Authorization", "Bearer $token")
    }

    // ==================== AUTH ====================
    suspend fun signUp(email: String, password: String, fullName: String): Result<AuthResponse> {
        return try {
            val response: HttpResponse = client.post("/auth/v1/signup") {
                contentType(ContentType.Application.Json)
                setBody(buildJsonObject {
                    put("email", email)
                    put("password", password)
                    putJsonObject("data") {
                        put("full_name", fullName)
                    }
                })
            }
            val body = response.body<String>()
            Result.success(AuthResponse())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun signIn(email: String, password: String): Result<AuthResponse> {
        return try {
            val response: HttpResponse = client.post("/auth/v1/token?grant_type=password") {
                contentType(ContentType.Application.Json)
                setBody(buildJsonObject {
                    put("email", email)
                    put("password", password)
                })
            }
            val body = response.body<String>()
            Result.success(AuthResponse())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun signOut(token: String): Result<Unit> {
        return try {
            client.post("/auth/v1/logout") {
                header("Authorization", "Bearer $token")
            }
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    // ==================== USERS ====================
    suspend fun getUsers(token: String): Result<List<User>> {
        return try {
            val response: HttpResponse = client.get("/rest/v1/users") {
                header("Authorization", "Bearer $token")
                parameter("select", "*")
            }
            Result.success(response.body())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getUserById(token: String, userId: String): Result<User> {
        return try {
            val response: HttpResponse = client.get("/rest/v1/users") {
                header("Authorization", "Bearer $token")
                parameter("id", "eq.$userId")
                parameter("select", "*")
                parameter("limit", 1)
            }
            val users = response.body<List<User>>()
            Result.success(users.firstOrNull() ?: throw Exception("User not found"))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun updateUser(token: String, userId: String, user: User): Result<User> {
        return try {
            val response: HttpResponse = client.patch("/rest/v1/users") {
                header("Authorization", "Bearer $token")
                contentType(ContentType.Application.Json)
                parameter("id", "eq.$userId")
                setBody(user)
            }
            Result.success(user)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    // ==================== POSTS ====================
    suspend fun getPosts(token: String): Result<List<Post>> {
        return try {
            val response: HttpResponse = client.get("/rest/v1/posts") {
                header("Authorization", "Bearer $token")
                parameter("select", "*,author:users(*)")
                parameter("order", "created_at.desc")
                parameter("limit", 50)
            }
            Result.success(response.body())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun createPost(token: String, post: Post): Result<Post> {
        return try {
            val response: HttpResponse = client.post("/rest/v1/posts") {
                header("Authorization", "Bearer $token")
                contentType(ContentType.Application.Json)
                setBody(post)
            }
            Result.success(post)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    // ==================== JOBS ====================
    suspend fun getJobs(token: String): Result<List<Job>> {
        return try {
            val response: HttpResponse = client.get("/rest/v1/jobs") {
                header("Authorization", "Bearer $token")
                parameter("select", "*,employer:users(*)")
                parameter("status", "eq.open")
                parameter("order", "created_at.desc")
                parameter("limit", 50)
            }
            Result.success(response.body())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun createJob(token: String, job: Job): Result<Job> {
        return try {
            val response: HttpResponse = client.post("/rest/v1/jobs") {
                header("Authorization", "Bearer $token")
                contentType(ContentType.Application.Json)
                setBody(job)
            }
            Result.success(job)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    // ==================== MESSAGES ====================
    suspend fun getConversations(token: String, userId: String): Result<List<Conversation>> {
        return try {
            val response: HttpResponse = client.get("/rest/v1/conversations") {
                header("Authorization", "Bearer $token")
                parameter("select", "*,otherParticipant:users!conversations_participant_2_id_fkey(*)")
                parameter("or", "(participant_1_id.eq.$userId,participant_2_id.eq.$userId)")
                parameter("order", "updated_at.desc")
            }
            Result.success(response.body())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getMessages(token: String, conversationId: String): Result<List<Message>> {
        return try {
            val response: HttpResponse = client.get("/rest/v1/messages") {
                header("Authorization", "Bearer $token")
                parameter("select", "*,sender:users(*)")
                parameter("conversation_id", "eq.$conversationId")
                parameter("order", "created_at.desc")
                parameter("limit", 100)
            }
            Result.success(response.body())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun sendMessage(token: String, message: Message): Result<Message> {
        return try {
            val response: HttpResponse = client.post("/rest/v1/messages") {
                header("Authorization", "Bearer $token")
                contentType(ContentType.Application.Json)
                setBody(message)
            }
            Result.success(message)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
