package com.fit2081.xinqing34050418assignment3.data.foodintakes;

import android.content.Context
import kotlinx.coroutines.flow.Flow
import com.fit2081.xinqing34050418assignment3.data.NutriTrackDatabase;

class FoodIntakeRepository(context: Context){
    // Create an instance of the FoodIntake DAO
    private val foodIntakeDao =
            NutriTrackDatabase.getDatabase(context).foodIntakeDao()

    /**
     * Retrieve all food intake from the database.
     * @return A Flow emitting a list of all food intake.
     */
    val allIntake: Flow<List<FoodIntake>> = foodIntakeDao.getAllFoodIntake()

    /**
     * Insert a new foodintake into the database.
     * @param attempt The FoodIntake object to be inserted.
     */
    suspend fun insert(attempt: FoodIntake) {
        foodIntakeDao.insert(attempt)
    }

    suspend fun upsertFoodIntake(foodIntake: FoodIntake) = foodIntakeDao.upsert(foodIntake)
    suspend fun getFoodIntakeOnce(patientId: String): FoodIntake =
        foodIntakeDao.getFoodIntakeOnce(patientId)

    /**
     * Retrieve food intake for a specific patient from the database.
     * @param patientId The ID of the patient.
     * @return food intake for the specified patient.
     */
    fun getFoodIntakeByPatientId(patientId: String): Flow<FoodIntake> =
            foodIntakeDao.getFoodIntakeByPatientId(patientId)

    suspend fun hasFilledQuestionnaire(patientId: String): Boolean = foodIntakeDao.hasFilledQuestionnaire(patientId)
}
