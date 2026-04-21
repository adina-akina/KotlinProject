package com.workshop.basics

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.workshop.basics.entity.Patient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

// 🧠 WORKSHOP CHALLENGE 1 - PART A: Sealed Classes
// Define a sealed interface PatientScreenState here!
sealed interface PatientScreenState {
    data object Idle : PatientScreenState
    data object Loading : PatientScreenState
    data class Success(val patient: Patient) : PatientScreenState
    data class Error(val message: String) : PatientScreenState
}

class PatientViewModel(private val sdk: PatientSDK) : ViewModel() {
    
    // The Zustand-like internal state
    private val _state = MutableStateFlow<PatientScreenState>(PatientScreenState.Idle)
    
    // The public read-only state observed by the UI
    val state: StateFlow<PatientScreenState> = _state.asStateFlow()

    init {
        loadPatient()
    }

    fun loadPatient() {
        // 🧠 WORKSHOP CHALLENGE 2: Background Magic Solution
        viewModelScope.launch {
            _state.update { PatientScreenState.Loading }
            try {
                val patient = sdk.getPatient(forceReload = true)
                _state.update { PatientScreenState.Success(patient) }
            } catch (e: Exception) {
                _state.update { PatientScreenState.Error(e.message ?: "Unknown Error") }
            }
        }
    }
}
