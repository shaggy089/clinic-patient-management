package com.clinic.management.database

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.clinic.management.models.Appointment

@Dao
interface AppointmentDao {
    @Insert
    suspend fun insert(appointment: Appointment): Long

    @Update
    suspend fun update(appointment: Appointment)

    @Delete
    suspend fun delete(appointment: Appointment)

    @Query("SELECT * FROM appointments WHERE id = :appointmentId")
    suspend fun getAppointmentById(appointmentId: Long): Appointment?

    @Query("SELECT * FROM appointments ORDER BY appointmentDate DESC")
    fun getAllAppointments(): LiveData<List<Appointment>>

    @Query("SELECT * FROM appointments WHERE patientId = :patientId ORDER BY appointmentDate DESC")
    fun getPatientAppointments(patientId: Long): LiveData<List<Appointment>>

    @Query("SELECT * FROM appointments WHERE status = :status ORDER BY appointmentDate DESC")
    fun getAppointmentsByStatus(status: String): LiveData<List<Appointment>>

    @Query("SELECT COUNT(*) FROM appointments WHERE status = 'SCHEDULED'")
    fun getUpcomingAppointmentCount(): LiveData<Long>

    @Query("DELETE FROM appointments WHERE id = :appointmentId")
    suspend fun deleteAppointmentById(appointmentId: Long)
}