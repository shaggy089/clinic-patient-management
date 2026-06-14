package com.clinic.management.models

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "patients")
data class Patient(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val firstName: String,
    val lastName: String,
    val email: String,
    val phoneNumber: String,
    val dateOfBirth: String,
    val gender: String,
    val address: String,
    val city: String,
    val postalCode: String,
    val bloodType: String = "",
    val medicalHistory: String = "",
    val allergies: String = "",
    val currentMedications: String = "",
    val emergencyContact: String = "",
    val emergencyPhone: String = "",
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
) {
    fun getFullName(): String = "$firstName $lastName"
}