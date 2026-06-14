package com.clinic.management.repository

import androidx.lifecycle.LiveData
import com.clinic.management.database.AppointmentDao
import com.clinic.management.models.Appointment
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class AppointmentRepository(private val appointmentDao: AppointmentDao) {

    val allAppointments: LiveData<List<Appointment>> = appointmentDao.getAllAppointments()
    val upcomingAppointments: LiveData<Long> = appointmentDao.getUpcomingAppointmentCount()

    fun getPatientAppointments(patientId: Long): LiveData<List<Appointment>> {
        return appointmentDao.getPatientAppointments(patientId)
    }

    fun getAppointmentsByStatus(status: String): LiveData<List<Appointment>> {
        return appointmentDao.getAppointmentsByStatus(status)
    }

    suspend fun insert(appointment: Appointment): Long = withContext(Dispatchers.IO) {
        appointmentDao.insert(appointment)
    }

    suspend fun update(appointment: Appointment) = withContext(Dispatchers.IO) {
        appointmentDao.update(appointment)
    }

    suspend fun delete(appointment: Appointment) = withContext(Dispatchers.IO) {
        appointmentDao.delete(appointment)
    }

    suspend fun getAppointmentById(appointmentId: Long): Appointment? = withContext(Dispatchers.IO) {
        appointmentDao.getAppointmentById(appointmentId)
    }

    suspend fun deleteAppointmentById(appointmentId: Long) = withContext(Dispatchers.IO) {
        appointmentDao.deleteAppointmentById(appointmentId)
    }
}