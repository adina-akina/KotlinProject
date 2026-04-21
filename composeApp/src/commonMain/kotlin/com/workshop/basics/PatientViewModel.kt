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
    // TODO: Add object Loading, data class Success(val patient: Patient), data class Error(val message: String)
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
        // 🧠 WORKSHOP CHALLENGE 2: Background Magic
        // 1. Wrap your fetching logic inside viewModelScope.launch { ... }
        // 2. Before fetching, emit the Loading state using _state.update { PatientScreenState.Loading }
        // 3. Call sdk.getPatient() inside a standard try/catch block
        // 4. On success, use .update to emit Success(patient)
        // 5. On catch (e: Exception), emit Error(e.message ?: "Unknown Error")
    }
}
