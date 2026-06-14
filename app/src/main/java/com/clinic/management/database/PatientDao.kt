package com.clinic.management.database

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.clinic.management.models.Patient

@Dao
interface PatientDao {
    @Insert
    suspend fun insert(patient: Patient): Long

    @Update
    suspend fun update(patient: Patient)

    @Delete
    suspend fun delete(patient: Patient)

    @Query("SELECT * FROM patients WHERE id = :patientId")
    suspend fun getPatientById(patientId: Long): Patient?

    @Query("SELECT * FROM patients")
    fun getAllPatients(): LiveData<List<Patient>>

    @Query("SELECT * FROM patients WHERE firstName LIKE '%' || :query || '%' OR lastName LIKE '%' || :query || '%' OR email LIKE '%' || :query || '%'")
    fun searchPatients(query: String): LiveData<List<Patient>>

    @Query("SELECT COUNT(*) FROM patients")
    fun getPatientCount(): LiveData<Long>

    @Query("DELETE FROM patients WHERE id = :patientId")
    suspend fun deletePatientById(patientId: Long)
}