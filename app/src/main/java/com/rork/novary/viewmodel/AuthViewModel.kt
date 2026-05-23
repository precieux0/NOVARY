package com.rork.novary.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rork.novary.data.model.User
import com.rork.novary.data.remote.SupabaseService
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class AuthState {
    data object Idle : AuthState()
    data object Loading : AuthState()
    data class Authenticated(val user: User, val token: String) : AuthState()
    data class Error(val message: String) : AuthState()
}

class AuthViewModel(private val service: SupabaseService = SupabaseService()) : ViewModel() {

    private val _authState = MutableStateFlow<AuthState>(AuthState.Idle)
    val authState: StateFlow<AuthState> = _authState.asStateFlow()

    private val _currentUser = MutableStateFlow<User?>(null)
    val currentUser: StateFlow<User?> = _currentUser.asStateFlow()

    fun signUp(email: String, password: String, fullName: String) {
        viewModelScope.launch {
            _authState.value = AuthState.Loading
            val result = service.signUp(email, password, fullName)
            result.fold(
                onSuccess = {
                    _authState.value = AuthState.Authenticated(
                        User(fullName = fullName, email = email),
                        ""
                    )
                },
                onFailure = { error ->
                    _authState.value = AuthState.Error(error.message ?: "Inscription échouée")
                }
            )
        }
    }

    fun signIn(email: String, password: String) {
        viewModelScope.launch {
            _authState.value = AuthState.Loading
            val result = service.signIn(email, password)
            result.fold(
                onSuccess = { response ->
                    val user = response.user ?: User(email = email)
                    _currentUser.value = user
                    _authState.value = AuthState.Authenticated(user, response.accessToken)
                },
                onFailure = { error ->
                    _authState.value = AuthState.Error(error.message ?: "Connexion échouée")
                }
            )
        }
    }

    fun signOut() {
        viewModelScope.launch {
            _authState.value = AuthState.Loading
            val token = (_authState.value as? AuthState.Authenticated)?.token ?: ""
            service.signOut(token)
            _authState.value = AuthState.Idle
            _currentUser.value = null
        }
    }

    fun resetState() {
        _authState.value = AuthState.Idle
    }
}
