package com.fit2081.xinqing34050418assignment3.data.foodintakes;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Upsert

import kotlinx.coroutines.flow.Flow

@Dao
interface FoodIntakeDao {
    /**
     * Inserts a new [FoodIntake] into the database.
     *
     * @param foodIntake The [FoodIntake] object to be inserted.
     */
    @Insert
    suspend fun insert(foodIntake: FoodIntake)

    //update if exist foodIntake, insert if not exist
    @Upsert
    suspend fun upsert(foodIntake: FoodIntake)

    @Query("SELECT * FROM food_intakes WHERE patientId = :patientId")
    suspend fun getFoodIntakeOnce(patientId: String): FoodIntake
    /**
     * Retrieves all [FoodIntake]s from the database as a [Flow] of lists.
     *
     * @return A [Flow] emitting a list of all [FoodIntake]s in the table.
     */
    @Query("SELECT * FROM food_intakes")
    fun getAllFoodIntake(): Flow<List<FoodIntake>>

    /**
     * Retrieves all [FoodIntake]s for a specific patient ID.
     */
    @Query("Select * FROM food_intakes WHERE patientId = :patientId")
    fun getFoodIntakeByPatientId(patientId: String): Flow<FoodIntake>

    @Query("SELECT EXISTS(SELECT 1 FROM food_intakes WHERE patientId = :patientId)")
    suspend fun hasFilledQuestionnaire(patientId: String): Boolean
}
