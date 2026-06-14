package com.clinic.management.repository

import androidx.lifecycle.LiveData
import com.clinic.management.database.PatientDao
import com.clinic.management.models.Patient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class PatientRepository(private val patientDao: PatientDao) {

    val allPatients: LiveData<List<Patient>> = patientDao.getAllPatients()
    val patientCount: LiveData<Long> = patientDao.getPatientCount()

    fun searchPatients(query: String): LiveData<List<Patient>> {
        return patientDao.searchPatients(query)
    }

    suspend fun insert(patient: Patient): Long = withContext(Dispatchers.IO) {
        patientDao.insert(patient)
    }

    suspend fun update(patient: Patient) = withContext(Dispatchers.IO) {
        patientDao.update(patient)
    }

    suspend fun delete(patient: Patient) = withContext(Dispatchers.IO) {
        patientDao.delete(patient)
    }

    suspend fun getPatientById(patientId: Long): Patient? = withContext(Dispatchers.IO) {
        patientDao.getPatientById(patientId)
    }

    suspend fun deletePatientById(patientId: Long) = withContext(Dispatchers.IO) {
        patientDao.deletePatientById(patientId)
    }
}