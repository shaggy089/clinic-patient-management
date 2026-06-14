package com.clinic.management.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.clinic.management.models.Patient
import com.clinic.management.repository.PatientRepository
import kotlinx.coroutines.launch

class PatientViewModel(private val repository: PatientRepository) : ViewModel() {

    val allPatients: LiveData<List<Patient>> = repository.allPatients
    val patientCount: LiveData<Long> = repository.patientCount

    fun searchPatients(query: String): LiveData<List<Patient>> {
        return repository.searchPatients(query)
    }

    fun addPatient(patient: Patient) {
        viewModelScope.launch {
            repository.insert(patient)
        }
    }

    fun updatePatient(patient: Patient) {
        viewModelScope.launch {
            repository.update(patient)
        }
    }

    fun deletePatient(patient: Patient) {
        viewModelScope.launch {
            repository.delete(patient)
        }
    }

    fun getPatientById(patientId: Long) {
        viewModelScope.launch {
            repository.getPatientById(patientId)
        }
    }
}

class PatientViewModelFactory(private val repository: PatientRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(PatientViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return PatientViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}