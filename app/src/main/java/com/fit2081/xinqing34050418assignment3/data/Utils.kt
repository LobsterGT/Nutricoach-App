package com.fit2081.xinqing34050418assignment3.data

import android.content.Context
import android.util.Log
import com.fit2081.xinqing34050418assignment3.data.patients.Patient
import java.io.BufferedReader
import java.io.InputStreamReader

object Utils {
    //some part of this function is inspired by ChatGPT
    fun readCsvFromAssets(context: Context, fileName: String): List<Patient> {
        var assets = context.assets // Get the asset manager.
        val patients = mutableListOf<Patient>()
        try {
            val inputStream = assets.open(fileName) // Open the file from assets.
            val reader = BufferedReader(InputStreamReader(inputStream))
            reader.useLines { lines ->
                val lineList = lines.toList()
                if (lineList.isNotEmpty()) {
                    val header = lineList[0].split(",") // Get header

                    lineList.drop(1).forEach { line -> // Skip the header row
                        val values = line.split(",")
                        val data = header.zip(values)
                            .toMap()

                        val id = data["User_ID"] ?: ""
                        val phoneNumber = data["PhoneNumber"] ?: ""
                        val patientSex = data["Sex"] ?: ""
                        val heifaTotalScore: Double
                        val discretionaryHeifaScore: Double
                        val vegetablesHeifaScore: Double
                        val fruitHeifaScore: Double
                        val grainsAndCerealsHeifaScore: Double
                        val wholeGrainsHeifaScore: Double
                        val meatAndAlternativesHeifaScore: Double
                        val dairyAndAlternativesHeifaScore: Double
                        val sodiumHeifaScore: Double
                        val alcoholHeifaScore: Double
                        val waterHeifaScore: Double
                        val sugarHeifaScore: Double
                        val saturatedFatHeifaScore: Double
                        val unsaturatedFatHeifaScore: Double
                        val fruitServeSize = data["Fruitservesize"]?.toDoubleOrNull() ?: 0.0
                        val fruitVariationScore  = data["Fruitvariationsscore"]?.toDoubleOrNull() ?: 0.0
                        if (patientSex.uppercase().equals("MALE")) {
                            heifaTotalScore = data["HEIFAtotalscoreMale"]?.toDoubleOrNull() ?: 0.0
                            discretionaryHeifaScore = data["DiscretionaryHEIFAscoreMale"]?.toDoubleOrNull() ?: 0.0
                            vegetablesHeifaScore = data["VegetablesHEIFAscoreMale"]?.toDoubleOrNull() ?: 0.0
                            fruitHeifaScore = data["FruitHEIFAscoreMale"]?.toDoubleOrNull() ?: 0.0
                            grainsAndCerealsHeifaScore = data["GrainsandcerealsHEIFAscoreMale"]?.toDoubleOrNull() ?: 0.0
                            wholeGrainsHeifaScore = data["WholegrainsHEIFAscoreMale"]?.toDoubleOrNull() ?: 0.0
                            meatAndAlternativesHeifaScore = data["MeatandalternativesHEIFAscoreMale"]?.toDoubleOrNull() ?: 0.0
                            dairyAndAlternativesHeifaScore = data["DairyandalternativesHEIFAscoreMale"]?.toDoubleOrNull() ?: 0.0
                            sodiumHeifaScore = data["SodiumHEIFAscoreMale"]?.toDoubleOrNull() ?: 0.0
                            alcoholHeifaScore = data["AlcoholHEIFAscoreMale"]?.toDoubleOrNull() ?: 0.0
                            waterHeifaScore = data["WaterHEIFAscoreMale"]?.toDoubleOrNull() ?: 0.0
                            sugarHeifaScore = data["SugarHEIFAscoreMale"]?.toDoubleOrNull() ?: 0.0
                            saturatedFatHeifaScore = data["SaturatedFatHEIFAscoreMale"]?.toDoubleOrNull() ?: 0.0
                            unsaturatedFatHeifaScore = data["UnsaturatedFatHEIFAscoreMale"]?.toDoubleOrNull() ?: 0.0
                        } else {
                            heifaTotalScore = data["HEIFAtotalscoreFemale"]?.toDoubleOrNull() ?: 0.0
                            discretionaryHeifaScore = data["DiscretionaryHEIFAscoreFemale"]?.toDoubleOrNull() ?: 0.0
                            vegetablesHeifaScore = data["VegetablesHEIFAscoreFemale"]?.toDoubleOrNull() ?: 0.0
                            fruitHeifaScore = data["FruitHEIFAscoreFemale"]?.toDoubleOrNull() ?: 0.0
                            grainsAndCerealsHeifaScore = data["GrainsandcerealsHEIFAscoreFemale"]?.toDoubleOrNull() ?: 0.0
                            wholeGrainsHeifaScore = data["WholegrainsHEIFAscoreFemale"]?.toDoubleOrNull() ?: 0.0
                            meatAndAlternativesHeifaScore = data["MeatandalternativesHEIFAscoreFemale"]?.toDoubleOrNull() ?: 0.0
                            dairyAndAlternativesHeifaScore = data["DairyandalternativesHEIFAscoreFemale"]?.toDoubleOrNull() ?: 0.0
                            sodiumHeifaScore = data["SodiumHEIFAscoreFemale"]?.toDoubleOrNull() ?: 0.0
                            alcoholHeifaScore = data["AlcoholHEIFAscoreFemale"]?.toDoubleOrNull() ?: 0.0
                            waterHeifaScore = data["WaterHEIFAscoreFemale"]?.toDoubleOrNull() ?: 0.0
                            sugarHeifaScore = data["SugarHEIFAscoreFemale"]?.toDoubleOrNull() ?: 0.0
                            saturatedFatHeifaScore = data["SaturatedFatHEIFAscoreFemale"]?.toDoubleOrNull() ?: 0.0
                            unsaturatedFatHeifaScore = data["UnsaturatedFatHEIFAscoreFemale"]?.toDoubleOrNull() ?: 0.0
                        }

                        // Create the Patient
                        patients.add(
                            Patient(
                                patientId = id,
                                phoneNumber = phoneNumber,
                                patientSex = patientSex,
                                heifaTotalScore = heifaTotalScore,
                                discretionaryHeifaScore = discretionaryHeifaScore,
                                vegetablesHeifaScore = vegetablesHeifaScore,
                                fruitHeifaScore = fruitHeifaScore,
                                grainsAndCerealsHeifaScore = grainsAndCerealsHeifaScore,
                                wholeGrainsHeifaScore = wholeGrainsHeifaScore,
                                meatAndAlternativesHeifaScore = meatAndAlternativesHeifaScore,
                                dairyAndAlternativesHeifaScore = dairyAndAlternativesHeifaScore,
                                sodiumHeifaScore = sodiumHeifaScore,
                                alcoholHeifaScore = alcoholHeifaScore,
                                waterHeifaScore = waterHeifaScore,
                                sugarHeifaScore = sugarHeifaScore,
                                saturatedFatHeifaScore = saturatedFatHeifaScore,
                                unsaturatedFatHeifaScore = unsaturatedFatHeifaScore,
                                fruitServeSize = fruitServeSize,
                                fruitVariationScore = fruitVariationScore
                            )
                        )
                    }
                }
            }
        } catch (e: Exception) {
            // Handle any exceptions that might occur during file reading.
            Log.e("UnknownError","Error Occurs when reading user data",e)
        }
        return patients
    }
}