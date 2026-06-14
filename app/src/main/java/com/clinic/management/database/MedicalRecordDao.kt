package com.clinic.management.database

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.clinic.management.models.MedicalRecord

@Dao
interface MedicalRecordDao {
    @Insert
    suspend fun insert(medicalRecord: MedicalRecord): Long

    @Update
    suspend fun update(medicalRecord: MedicalRecord)

    @Delete
    suspend fun delete(medicalRecord: MedicalRecord)

    @Query("SELECT * FROM medical_records WHERE id = :recordId")
    suspend fun getRecordById(recordId: Long): MedicalRecord?

    @Query("SELECT * FROM medical_records WHERE patientId = :patientId ORDER BY recordDate DESC")
    fun getPatientMedicalRecords(patientId: Long): LiveData<List<MedicalRecord>>

    @Query("SELECT * FROM medical_records WHERE patientId = :patientId AND recordType = :recordType ORDER BY recordDate DESC")
    fun getRecordsByType(patientId: Long, recordType: String): LiveData<List<MedicalRecord>>

    @Query("SELECT * FROM medical_records ORDER BY recordDate DESC")
    fun getAllMedicalRecords(): LiveData<List<MedicalRecord>>

    @Query("DELETE FROM medical_records WHERE id = :recordId")
    suspend fun deleteRecordById(recordId: Long)
}