package com.fit2081.xinqing34050418assignment3.data.patients;

import android.content.Context
import kotlinx.coroutines.flow.Flow
import com.fit2081.xinqing34050418assignment3.data.NutriTrackDatabase

class PatientRepository(context: Context) {

    // Get the PatientDao instance from the database
    private val patientDao = NutriTrackDatabase.getDatabase(context).patientDao()

    /**
     * Inserts a new patient into the database.
     * @param patient The patient object to be inserted.
     */
    suspend fun insertPatient(patient: Patient) {
        patientDao.insert(patient)
    }

    /**
     * Retrieves a patient from the database by their ID.
     * @param patientId The ID of the patient to retrieve.
     * @return The patient object with the given ID.
     */
    suspend fun getPatientById(patientId: String): Patient {
        return patientDao.getPatientById(patientId)
    }

    /**
     * Retrieves all patients from the database as a Flow.
     * This allows observing changes to the patient list over time.
     * @return A Flow emitting a list of all patients.
     */
    suspend fun getAllPatients(): List<Patient> = patientDao.getAll()

    fun getRegisteredPatients(): Flow<List<Patient>> = patientDao.getRegisteredPatient()

    fun getUnregisteredPatients(): Flow<List<Patient>> = patientDao.getUnregisteredPatient()

    suspend fun getFemaleAverageHeifaScore(): Double = patientDao.getFemaleAverageHeifaScore()
    suspend fun getMaleAverageHeifaScore(): Double = patientDao.getMaleAverageHeifaScore()
    suspend fun updatePatient(patient: Patient) = patientDao.updatePatient(patient)

}
