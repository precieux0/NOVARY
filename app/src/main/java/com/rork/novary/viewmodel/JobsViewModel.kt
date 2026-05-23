package com.rork.novary.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rork.novary.data.model.Job
import com.rork.novary.data.remote.SupabaseService
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class JobsState {
    data object Idle : JobsState()
    data object Loading : JobsState()
    data class Success(val jobs: List<Job>) : JobsState()
    data class Error(val message: String) : JobsState()
}

class JobsViewModel(private val service: SupabaseService = SupabaseService()) : ViewModel() {

    private val _jobsState = MutableStateFlow<JobsState>(JobsState.Idle)
    val jobsState: StateFlow<JobsState> = _jobsState.asStateFlow()

    private val _jobs = MutableStateFlow<List<Job>>(emptyList())
    val jobs: StateFlow<List<Job>> = _jobs.asStateFlow()

    fun loadJobs(token: String) {
        viewModelScope.launch {
            _jobsState.value = JobsState.Loading
            val result = service.getJobs(token)
            result.fold(
                onSuccess = { jobs ->
                    _jobs.value = jobs
                    _jobsState.value = JobsState.Success(jobs)
                },
                onFailure = { error ->
                    _jobsState.value = JobsState.Error(error.message ?: "Erreur de chargement")
                }
            )
        }
    }
}
