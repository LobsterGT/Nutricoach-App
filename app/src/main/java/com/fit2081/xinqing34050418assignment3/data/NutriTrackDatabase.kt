package com.fit2081.xinqing34050418assignment3.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.fit2081.xinqing34050418assignment3.data.NutriCoachTips.NutriCoachTipsDao
import com.fit2081.xinqing34050418assignment3.data.NutriCoachTips.NutriCoachTips
import com.fit2081.xinqing34050418assignment3.data.foodintakes.FoodIntake
import com.fit2081.xinqing34050418assignment3.data.foodintakes.FoodIntakeDao
import com.fit2081.xinqing34050418assignment3.data.patients.Patient
import com.fit2081.xinqing34050418assignment3.data.patients.PatientDao

@Database(entities = [Patient::class, FoodIntake::class, NutriCoachTips::class], version = 1, exportSchema = false)
abstract class NutriTrackDatabase : RoomDatabase()  {
    /**
     * Provides access to the PatientDao interface for performing
     * database operations on patient entities.
     * @return PatientDao instance.
     */
    abstract fun patientDao(): PatientDao

    /**
     * Provides access to the FoodIntakeDao interface for
     * performing database operations on FoodIntake entities.
     * @return FoodIntakeDao instance.
     */
    abstract fun foodIntakeDao(): FoodIntakeDao

    abstract fun nutriCoachTipsDao(): NutriCoachTipsDao

    companion object {
        // Singleton instance of the database
        @Volatile
        private var Instance: NutriTrackDatabase? = null

        /**
         * Retrieves the singleton instance of the database.
         * If an instance already exists, it returns the existing
         * instance. Otherwise, it creates a new instance of the database.
         * @param context The context of the application.
         * @return The singleton instance of NutriTrackDatabase.
         */
        fun getDatabase(context: Context): NutriTrackDatabase {
            return Instance ?: synchronized(this) {
                Room.databaseBuilder(context, NutriTrackDatabase::class.java, "item_database")
                    .build()
                    .also { Instance = it }
            }
        }
    }
}