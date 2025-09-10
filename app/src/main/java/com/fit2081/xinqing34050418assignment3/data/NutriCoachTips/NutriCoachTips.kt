package com.fit2081.xinqing34050418assignment3.data.NutriCoachTips

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import com.fit2081.xinqing34050418assignment3.data.patients.Patient

@Entity(
    tableName = "nutri_coach_tips",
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
data class NutriCoachTips(
    // Primary key with auto-generation
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val patientId: String, //foreign key
    val tips: String
)