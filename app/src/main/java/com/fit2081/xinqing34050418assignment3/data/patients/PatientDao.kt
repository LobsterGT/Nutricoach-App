package com.fit2081.xinqing34050418assignment3.data.patients;

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface PatientDao {
    /**
     * Inserts a new patient into the database.
     *
     * @param patient The [Patient] object to be inserted.
     */
    @Insert
    suspend fun insert(patient: Patient)

    @Update
    suspend fun updatePatient(patient: Patient)

    /**
     * Retrieves a patient from the database based on their ID.
     *
     * @param patientId The ID of the patient to retrieve.
     * @return The [Patient] object if found,
     * null otherwise (handled by Room as per suspend function).
     */
    @Query("SELECT * FROM patients WHERE patientId = :patientId")
    suspend fun getPatientById(patientId: String): Patient


    @Query("SELECT * FROM patients")
    suspend fun getAll(): List<Patient>

    @Query("SELECT * FROM patients WHERE hasRegistered = false")
    fun getUnregisteredPatient(): Flow<List<Patient>>

    @Query("SELECT * FROM patients WHERE hasRegistered = true")
    fun getRegisteredPatient(): Flow<List<Patient>>

    @Query("SELECT AVG(heifaTotalScore) AS avgTotal FROM patients WHERE UPPER(patientSex) = UPPER('male')")
    suspend fun getMaleAverageHeifaScore(): Double

    @Query("SELECT AVG(heifaTotalScore) AS avgTotal FROM patients WHERE UPPER(patientSex) = UPPER('female')")
    suspend fun getFemaleAverageHeifaScore(): Double
}
