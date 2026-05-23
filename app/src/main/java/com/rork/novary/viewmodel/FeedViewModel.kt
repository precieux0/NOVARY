package com.rork.novary.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rork.novary.data.model.Post
import com.rork.novary.data.remote.SupabaseService
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class FeedState {
    data object Idle : FeedState()
    data object Loading : FeedState()
    data class Success(val posts: List<Post>) : FeedState()
    data class Error(val message: String) : FeedState()
}

class FeedViewModel(private val service: SupabaseService = SupabaseService()) : ViewModel() {

    private val _feedState = MutableStateFlow<FeedState>(FeedState.Idle)
    val feedState: StateFlow<FeedState> = _feedState.asStateFlow()

    private val _posts = MutableStateFlow<List<Post>>(emptyList())
    val posts: StateFlow<List<Post>> = _posts.asStateFlow()

    fun loadPosts(token: String) {
        viewModelScope.launch {
            _feedState.value = FeedState.Loading
            val result = service.getPosts(token)
            result.fold(
                onSuccess = { posts ->
                    _posts.value = posts
                    _feedState.value = FeedState.Success(posts)
                },
                onFailure = { error ->
                    _feedState.value = FeedState.Error(error.message ?: "Erreur de chargement")
                }
            )
        }
    }

    fun createPost(token: String, content: String) {
        viewModelScope.launch {
            val post = Post(userId = "current", content = content)
            val result = service.createPost(token, post)
            result.fold(
                onSuccess = {
                    loadPosts(token)
                },
                onFailure = { }
            )
        }
    }
}
