package com.clinic.management.repository

import androidx.lifecycle.LiveData
import com.clinic.management.database.MedicalRecordDao
import com.clinic.management.models.MedicalRecord
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class MedicalRecordRepository(private val medicalRecordDao: MedicalRecordDao) {

    val allMedicalRecords: LiveData<List<MedicalRecord>> = medicalRecordDao.getAllMedicalRecords()

    fun getPatientMedicalRecords(patientId: Long): LiveData<List<MedicalRecord>> {
        return medicalRecordDao.getPatientMedicalRecords(patientId)
    }

    fun getRecordsByType(patientId: Long, recordType: String): LiveData<List<MedicalRecord>> {
        return medicalRecordDao.getRecordsByType(patientId, recordType)
    }

    suspend fun insert(medicalRecord: MedicalRecord): Long = withContext(Dispatchers.IO) {
        medicalRecordDao.insert(medicalRecord)
    }

    suspend fun update(medicalRecord: MedicalRecord) = withContext(Dispatchers.IO) {
        medicalRecordDao.update(medicalRecord)
    }

    suspend fun delete(medicalRecord: MedicalRecord) = withContext(Dispatchers.IO) {
        medicalRecordDao.delete(medicalRecord)
    }

    suspend fun getRecordById(recordId: Long): MedicalRecord? = withContext(Dispatchers.IO) {
        medicalRecordDao.getRecordById(recordId)
    }

    suspend fun deleteRecordById(recordId: Long) = withContext(Dispatchers.IO) {
        medicalRecordDao.deleteRecordById(recordId)
    }
}