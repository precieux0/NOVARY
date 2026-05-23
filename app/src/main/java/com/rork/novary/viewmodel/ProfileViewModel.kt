package com.rork.novary.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rork.novary.data.model.User
import com.rork.novary.data.remote.SupabaseService
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class ProfileState {
    data object Idle : ProfileState()
    data object Loading : ProfileState()
    data class Success(val user: User) : ProfileState()
    data class Error(val message: String) : ProfileState()
}

class ProfileViewModel(private val service: SupabaseService = SupabaseService()) : ViewModel() {

    private val _profileState = MutableStateFlow<ProfileState>(ProfileState.Idle)
    val profileState: StateFlow<ProfileState> = _profileState.asStateFlow()

    fun loadProfile(token: String, userId: String) {
        viewModelScope.launch {
            _profileState.value = ProfileState.Loading
            val result = service.getUserById(token, userId)
            result.fold(
                onSuccess = { user ->
                    _profileState.value = ProfileState.Success(user)
                },
                onFailure = { error ->
                    _profileState.value = ProfileState.Error(error.message ?: "Profil introuvable")
                }
            )
        }
    }

    fun updateProfile(token: String, userId: String, user: User) {
        viewModelScope.launch {
            _profileState.value = ProfileState.Loading
            val result = service.updateUser(token, userId, user)
            result.fold(
                onSuccess = { updatedUser ->
                    _profileState.value = ProfileState.Success(updatedUser)
                },
                onFailure = { error ->
                    _profileState.value = ProfileState.Error(error.message ?: "Mise à jour échouée")
                }
            )
        }
    }
}
