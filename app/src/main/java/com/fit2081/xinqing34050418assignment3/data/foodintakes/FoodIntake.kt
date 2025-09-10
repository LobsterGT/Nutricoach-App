package com.fit2081.xinqing34050418assignment3.data.foodintakes

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import com.fit2081.xinqing34050418assignment3.data.patients.Patient

@Entity(
    tableName = "food_intakes",
    foreignKeys = [
        ForeignKey(
            entity = Patient::class,
            parentColumns = ["patientId"],
            childColumns = ["patientId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["patientId"])]
)
data class FoodIntake(
    // Primary key with auto-generation
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val patientId: String, //foreign key
    val canEatFruits: Boolean,
    val canEatVegetables: Boolean,
    val canEatGrains: Boolean,
    val canEatRedMeat: Boolean,
    val canEatSeafood: Boolean,
    val canEatPoultry: Boolean,
    val canEatFish: Boolean,
    val canEatEggs: Boolean,
    val canEatNuts: Boolean,
    val patientPersona: String,
    val mealTime: String,
    val sleepTime: String,
    val wakeTime: String
)
