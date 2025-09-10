package com.fit2081.xinqing34050418assignment3.data.patients

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "patients")
data class Patient(
    @PrimaryKey
    val patientId: String,

    val phoneNumber: String,
    val patientSex: String,
    val heifaTotalScore: Double,
    val discretionaryHeifaScore: Double,
    val vegetablesHeifaScore: Double,
    val fruitHeifaScore: Double,
    val grainsAndCerealsHeifaScore: Double,
    val wholeGrainsHeifaScore: Double,
    val meatAndAlternativesHeifaScore: Double,
    val dairyAndAlternativesHeifaScore: Double,
    val sodiumHeifaScore: Double,
    val alcoholHeifaScore: Double,
    val waterHeifaScore: Double,
    val sugarHeifaScore: Double,
    val saturatedFatHeifaScore: Double,
    val unsaturatedFatHeifaScore: Double,
    val patientPassword: String? = null,
    val fruitServeSize: Double,
    val fruitVariationScore: Double,
    val patientName:String? = null,
    val hasRegistered: Boolean? = false
)
