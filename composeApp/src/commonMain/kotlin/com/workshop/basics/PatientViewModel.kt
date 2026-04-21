package com.workshop.basics

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.workshop.basics.entity.Patient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

// This is your "Sealed Class" / loading state model
data class PatientScreenState(
    val isLoading: Boolean = false,
    val patient: Patient? = null,
    val error: String? = null
)

class PatientViewModel(private val sdk: PatientSDK) : ViewModel() {
    
    // The Zustand-like internal state
    private val _state = MutableStateFlow(PatientScreenState())
    
    // The public read-only state observed by the UI
    val state: StateFlow<PatientScreenState> = _state.asStateFlow()

    init {
        loadPatient()
    }

    fun loadPatient() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }
            try {
                val patient = sdk.getPatient(forceReload = true)
                _state.update { it.copy(isLoading = false, patient = patient) }
            } catch (e: Exception) {
                println("Ktor API Error: ${e.message}")
                e.printStackTrace()
                _state.update { it.copy(isLoading = false, error = e.message) }
            }
        }
    }
}
