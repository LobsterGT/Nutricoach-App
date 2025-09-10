package com.fit2081.xinqing34050418assignment3.data.NutriCoachTips

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Upsert

@Dao
interface NutriCoachTipsDao {
    /**
     * Inserts a new [NutriCoachTips] into the database.
     *
     * @param nutriCoachTips: NutriCoachTipsTips] object to be inserted.
     */
    @Insert
    suspend fun insert(nutriCoachTips: NutriCoachTips)

    //update if exist nutriCoachTips: NutriCoachTipsexist
    @Upsert
    suspend fun upsert(nutriCoachTips: NutriCoachTips)

    /**
     * Retrieves all [NutriCoachTips]s for a specific patient ID.
     */
    @Query("Select * FROM nutri_coach_tips WHERE patientId = :patientId")
    suspend fun getAllTipsByPatientId(patientId: String): List<NutriCoachTips>
}