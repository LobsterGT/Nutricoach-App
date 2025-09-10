package com.fit2081.xinqing34050418assignment3.data.patients

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.fit2081.xinqing34050418assignment3.BuildConfig
import com.fit2081.xinqing34050418assignment3.data.NutriCoachTips.UiState
import com.google.ai.client.generativeai.GenerativeModel
import com.google.ai.client.generativeai.type.content
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ClinicianDashboardViewModel(context: Context) : ViewModel() {

    val repository = PatientRepository(context = context)

    private val _averageMaleHeifaScore = MutableStateFlow(0.0)
    val averageMaleHeifaScore: StateFlow<Double> = _averageMaleHeifaScore.asStateFlow()

    private val _averageFemaleHeifaScore = MutableStateFlow(0.0)
    val averageFemaleHeifaScore: StateFlow<Double> = _averageFemaleHeifaScore.asStateFlow()

    fun calculateAverageScore() {
        viewModelScope.launch {
            _averageMaleHeifaScore.value = repository.getMaleAverageHeifaScore()
            _averageFemaleHeifaScore.value = repository.getFemaleAverageHeifaScore()
        }
    }

    fun clearDashboard() {
        _uiState.value = UiState.Initial
        _dataPattern.value = listOf("")
    }

    private val _dataPattern = MutableStateFlow(listOf(""))
    val dataPatern: StateFlow<List<String>> = _dataPattern.asStateFlow()
    fun setDataPattern(newVal: List<String>) {
        _dataPattern.value = newVal
    }

    init{
        calculateAverageScore()
    }

    private val _uiState: MutableStateFlow<UiState> =
        MutableStateFlow(UiState.Initial)
    val uiState: StateFlow<UiState> =
        _uiState.asStateFlow()

    private val generativeModel = GenerativeModel(
        modelName = "gemini-1.5-flash",
        apiKey = BuildConfig.apiKey
    )

    //the use of joinToString is inspired by ChatGPT
    fun patientToPrompt(patients: List<Patient>): String{
        val header = listOf(
            "Sex",
            "HEIFA Total Score",
            "Discretionary HEIFA Score",
            "Vegetables HEIFA Score",
            "Fruit HEIFA Score",
            "Grains and Cereals HEIFA Score",
            "Whole Grains HEIFA Score",
            "Meat and Alternatives HEIFA Score",
            "Dairy and Alternatives HEIFA Score",
            "Sodium HEIFA Score",
            "Alcohol HEIFA Score",
            "Water HEIFA Score",
            "Sugar HEIFA Score",
            "Saturated Fat HEIFA Score",
            "Unsaturated Fat HEIFA Score"
        ).joinToString(", ")

        val rows = patients.joinToString("\n") { patient ->
            listOf(
                patient.patientSex,
                patient.heifaTotalScore,
                patient.discretionaryHeifaScore,
                patient.vegetablesHeifaScore,
                patient.fruitHeifaScore,
                patient.grainsAndCerealsHeifaScore,
                patient.wholeGrainsHeifaScore,
                patient.meatAndAlternativesHeifaScore,
                patient.dairyAndAlternativesHeifaScore,
                patient.sodiumHeifaScore,
                patient.alcoholHeifaScore,
                patient.waterHeifaScore,
                patient.sugarHeifaScore,
                patient.saturatedFatHeifaScore,
                patient.unsaturatedFatHeifaScore
            ).joinToString(", ")
        }
        return "$header\n$rows"
    }

    fun sendPrompt(
        prompt:String
    ) {
        _uiState.value = UiState.Loading

        viewModelScope.launch(Dispatchers.IO) {
            try {
                val patients = repository.getAllPatients()
                val dataPatternPrompt = prompt + "\n" + patientToPrompt(patients)
                val response = generativeModel.generateContent(
                    content {
                        text(dataPatternPrompt)
                    }
                )
                response.text?.let { outputContent ->
                    // Split by newline and trim each line, filter out empty lines
                    val output = outputContent
                        .split("\n")
                        .map { it.trim() }
                        .filter { it.isNotEmpty() }

                    _uiState.value = UiState.SuccessList(output)
                }
            } catch (e: Exception) {
                _uiState.value = UiState.Error(e.localizedMessage ?: "")
            }
        }
    }

    class ClinicianDashboardViewModelFactory(context: Context) : ViewModelProvider.Factory {
        private val context = context.applicationContext
        override fun <T : ViewModel> create(modelClass: Class<T>): T =
            ClinicianDashboardViewModel(context) as T
    }
}