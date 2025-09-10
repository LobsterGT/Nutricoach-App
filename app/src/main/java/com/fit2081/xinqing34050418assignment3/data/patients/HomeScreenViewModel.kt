package com.fit2081.xinqing34050418assignment3.data.patients

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.fit2081.xinqing34050418assignment3.data.NutriCoachTips.UiState
import com.fit2081.xinqing34050418assignment3.data.network.FruitsRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import com.google.ai.client.generativeai.GenerativeModel
import com.google.ai.client.generativeai.type.content
import com.fit2081.xinqing34050418assignment3.BuildConfig
import com.fit2081.xinqing34050418assignment3.data.NutriCoachTips.NutriCoachTips
import com.fit2081.xinqing34050418assignment3.data.NutriCoachTips.NutriCoachTipsRepository

class HomeScreenViewModel(context: Context, patientId: String) : ViewModel() {

    val repository = PatientRepository(context = context)
    val fruitsRepository = FruitsRepository()
    val nutriCoachTipsRepository = NutriCoachTipsRepository(context = context)

    private val _patientId = MutableStateFlow("")
    val patientId: StateFlow<String> = _patientId.asStateFlow()
    fun setPatientId(newId: String) {
        _patientId.value = newId
    }

    private val _patientName = MutableStateFlow("")
    val patientName: StateFlow<String> = _patientName.asStateFlow()

    // Phone
    private val _patientPhone = MutableStateFlow("")
    val patientPhone: StateFlow<String> = _patientPhone.asStateFlow()
    fun setPhone(newPhone: String) {
        _patientPhone.value = newPhone
    }

    private val _patientTotalScore = MutableStateFlow(0.0)
    val patientTotalScore: StateFlow<Double> = _patientTotalScore.asStateFlow()

    private val _patientSex = MutableStateFlow("")

    init{
        loadPatientData(patientId)
        loadPatientScore(patientId)
    }

    private val _selectedItem = MutableStateFlow(0)
    val selectedItem: StateFlow<Int> = _selectedItem.asStateFlow()
    fun setSelectedItem(newItem: Int) {
        _selectedItem.value = newItem
    }

    private val _fruitName = MutableStateFlow("")
    val fruitName: StateFlow<String> = _fruitName.asStateFlow()
    fun setFruitName(newId: String) {
        _fruitName.value = newId
    }

    private val _fruitFamily = MutableStateFlow("")
    val fruitFamily: StateFlow<String> = _fruitFamily.asStateFlow()
    fun setFruitFamily(newVal: String) {
        _fruitFamily.value = newVal
    }

    private val _fruitCalories = MutableStateFlow(0.0)
    val fruitCalories: StateFlow<Double> = _fruitCalories.asStateFlow()
    fun setFruitCalories(newVal: Double) {
        _fruitCalories.value = newVal
    }

    private val _fruitFat = MutableStateFlow(0.0)
    val fruitFat: StateFlow<Double> = _fruitFat.asStateFlow()
    fun setFruitFat(newVal: Double) {
        _fruitFat.value = newVal
    }

    private val _fruitSugar = MutableStateFlow(0.0)
    val fruitSugar: StateFlow<Double> = _fruitSugar.asStateFlow()
    fun setFruitSugar(newVal: Double) {
        _fruitSugar.value = newVal
    }

    private val _fruitCarbohydrates = MutableStateFlow(0.0)
    val fruitCarbohydrates: StateFlow<Double> = _fruitCarbohydrates.asStateFlow()
    fun setFruitCarbohydrates(newVal: Double) {
        _fruitCarbohydrates.value = newVal
    }

    private val _fruitProtein = MutableStateFlow(0.0)
    val fruitProtein: StateFlow<Double> = _fruitProtein.asStateFlow()
    fun setFruitProtein(newVal: Double) {
        _fruitProtein.value = newVal
    }

    private val _vegetableScore = MutableStateFlow(0.0)
    val vegetableScore: StateFlow<Double> = _vegetableScore.asStateFlow()

    private val _fruitScore = MutableStateFlow(0.0)
    val fruitScore: StateFlow<Double> = _fruitScore.asStateFlow()

    private val _grainsCerealsScore = MutableStateFlow(0.0)
    val grainsCerealsScore: StateFlow<Double> = _grainsCerealsScore.asStateFlow()

    private val _wholeGrainsScore = MutableStateFlow(0.0)
    val wholeGrainsScore: StateFlow<Double> = _wholeGrainsScore.asStateFlow()

    private val _meatAlternativesScore = MutableStateFlow(0.0)
    val meatAlternativesScore: StateFlow<Double> = _meatAlternativesScore.asStateFlow()

    private val _dairyScore = MutableStateFlow(0.0)
    val dairyScore: StateFlow<Double> = _dairyScore.asStateFlow()

    private val _waterScore = MutableStateFlow(0.0)
    val waterScore: StateFlow<Double> = _waterScore.asStateFlow()

    private val _unsaturatedFatsScore = MutableStateFlow(0.0)
    val unsaturatedFatsScore: StateFlow<Double> = _unsaturatedFatsScore.asStateFlow()

    private val _sodiumScore = MutableStateFlow(0.0)
    val sodiumScore: StateFlow<Double> = _sodiumScore.asStateFlow()

    private val _sugarScore = MutableStateFlow(0.0)
    val sugarScore: StateFlow<Double> = _sugarScore.asStateFlow()

    private val _alcoholScore = MutableStateFlow(0.0)
    val alcoholScore: StateFlow<Double> = _alcoholScore.asStateFlow()

    private val _discretionaryFoodsScore = MutableStateFlow(0.0)
    val discretionaryFoodsScore: StateFlow<Double> = _discretionaryFoodsScore.asStateFlow()

    private val _saturatedFatsScore = MutableStateFlow(0.0)
    val saturatedFatsScore: StateFlow<Double> = _saturatedFatsScore.asStateFlow()

    private val _foundFruit = MutableStateFlow(true)
    val foundFruit: StateFlow<Boolean> = _foundFruit.asStateFlow()

    //update and return true if found fruit, else return false
    fun updateFruitDetail(){
        viewModelScope.launch {
            val data = fruitsRepository.getFruitDetails(fruitName.value)
            if (data != null){
                _foundFruit.value = true
                data.let {
                    _fruitFamily.value = it.family
                    _fruitCalories.value = it.nutritions.calories
                    _fruitFat.value = it.nutritions.fat
                    _fruitSugar.value = it.nutritions.sugar
                    _fruitCarbohydrates.value = it.nutritions.carbohydrates
                    _fruitProtein.value = it.nutritions.protein
                }
            }else{
                _fruitFamily.value = ""
                _fruitCalories.value = 0.0
                _fruitFat.value = 0.0
                _fruitSugar.value = 0.0
                _fruitCarbohydrates.value = 0.0
                _fruitProtein.value = 0.0
                _foundFruit.value = false
            }
        }
    }

    private fun loadPatientScore(patientId: String) {
        //load data into view model
        viewModelScope.launch {
            val currentPatient = getPatientById(patientId)
            _vegetableScore.value = currentPatient.vegetablesHeifaScore
            _fruitScore.value = currentPatient.fruitHeifaScore
            _grainsCerealsScore.value = currentPatient.grainsAndCerealsHeifaScore
            _wholeGrainsScore.value = currentPatient.wholeGrainsHeifaScore
            _meatAlternativesScore.value = currentPatient.meatAndAlternativesHeifaScore
            _dairyScore.value = currentPatient.dairyAndAlternativesHeifaScore
            _waterScore.value = currentPatient.waterHeifaScore
            _unsaturatedFatsScore.value = currentPatient.unsaturatedFatHeifaScore
            _sodiumScore.value = currentPatient.sodiumHeifaScore
            _sugarScore.value = currentPatient.sugarHeifaScore
            _alcoholScore.value = currentPatient.alcoholHeifaScore
            _discretionaryFoodsScore.value = currentPatient.discretionaryHeifaScore
            _saturatedFatsScore.value = currentPatient.saturatedFatHeifaScore
            _patientTotalScore.value = currentPatient.heifaTotalScore
            _fruitVariationScore.value = currentPatient.fruitVariationScore
            _fruitServeSize.value = currentPatient.fruitServeSize
        }
    }

    suspend fun getPatientById(patientId: String): Patient {
        return repository.getPatientById(patientId)
    }

    fun loadPatientData(patientId: String) {
        //load data into view model
        viewModelScope.launch {
            val currentPatient = getPatientById(patientId)
            //load data if data exist, else do nothing
            _patientName.value = currentPatient.patientName.toString()
            _patientPhone.value = currentPatient.phoneNumber
            _patientId.value = patientId
            _patientSex.value = currentPatient.patientSex
            _patientTotalScore.value = currentPatient.heifaTotalScore
        }
    }

    //Gen AI
    private val _uiState: MutableStateFlow<UiState> =
        MutableStateFlow(UiState.Initial)
    val uiState: StateFlow<UiState> =
        _uiState.asStateFlow()

    private val generativeModel = GenerativeModel(
        modelName = "gemini-1.5-flash",
        apiKey = BuildConfig.apiKey
    )

    private val _AIResult = MutableStateFlow("")
    val AIResult: StateFlow<String> = _AIResult.asStateFlow()
    fun setAIResult(newVal: String) {
        _AIResult.value = newVal
    }

    fun sendPrompt(
        prompt: String
    ) {
        _uiState.value = UiState.Loading

        viewModelScope.launch(Dispatchers.IO) {
            try {
                val promptWithFoodScore = prompt + ", patient Sex: ${_patientSex.value}" +
                                            ", Total HEIFA Score: ${_patientTotalScore.value}" +
                                            ", sugar HEIFA score: ${_sugarScore.value}" +
                                            ", vegetable HEIFA score: ${_vegetableScore.value}" +
                                            ", fruit HEIFA score: ${_fruitScore.value}" +
                                            ", grains/cereals HEIFA score: ${_grainsCerealsScore.value}" +
                                            ", whole grains HEIFA score: ${_wholeGrainsScore.value}" +
                                            ", meat/alternatives HEIFA score: ${_meatAlternativesScore.value}" +
                                            ", dairy HEIFA score: ${_dairyScore.value}" +
                                            ", water HEIFA score: ${_waterScore.value}" +
                                            ", unsaturated fats HEIFA score: ${_unsaturatedFatsScore.value}" +
                                            ", sodium HEIFA score: ${_sodiumScore.value}" +
                                            ", alcohol HEIFA score: ${_alcoholScore.value}" +
                                            ", discretionary foods HEIFA score: ${_discretionaryFoodsScore.value}" +
                                            ", saturated fats HEIFA score: ${_saturatedFatsScore.value}"

                val response = generativeModel.generateContent(
                    content {
                        text(promptWithFoodScore)
                    }
                )
                response.text?.let { outputContent ->
                    _uiState.value = UiState.Success(outputContent)
                    insertTips(NutriCoachTips(0, _patientId.value, outputContent))
                }
            } catch (e: Exception) {
                _uiState.value = UiState.Error(e.localizedMessage ?: "")
            }
        }
    }

    private val _showAiTips = MutableStateFlow(false)
    val showAiTips: StateFlow<Boolean> = _showAiTips.asStateFlow()
    fun setShowAiTips(newVal: Boolean) {
        _showAiTips.value = newVal
    }

    private val _allTips = MutableStateFlow<List<NutriCoachTips>>(emptyList())

    val allTips: StateFlow<List<NutriCoachTips>>
        get() = _allTips.asStateFlow()

    fun refreshTips() {
        viewModelScope.launch {
            _allTips.value = nutriCoachTipsRepository.getAllTipsByPatientId(_patientId.value)
        }
    }

    suspend fun insertTips(tips: NutriCoachTips) = nutriCoachTipsRepository.insertTips(tips)

    fun clearNutriCoachFields() {
        _foundFruit.value = true
        _fruitFamily.value = ""
        _fruitCalories.value = 0.0
        _fruitFat.value = 0.0
        _fruitSugar.value = 0.0
        _fruitCarbohydrates.value = 0.0
        _fruitProtein.value = 0.0
        _AIResult.value = ""
        _uiState.value = UiState.Initial
        _fruitName.value = ""
    }

    private val _fruitServeSize = MutableStateFlow(0.0)
    val fruitServeSize: StateFlow<Double> = _fruitServeSize.asStateFlow()

    private val _fruitVariationScore = MutableStateFlow(0.0)
    val fruitVariationScore: StateFlow<Double> = _fruitVariationScore.asStateFlow()

    fun checkOptimalFruitScore(): Boolean{
        if(_fruitServeSize.value >= 2 && _fruitVariationScore.value >= 2){
            return true
        }
        return false
    }

    private val _imageUrl = MutableStateFlow("https://picsum.photos/300/200?random=${System.currentTimeMillis()}")
    val imageUrl: StateFlow<String> = _imageUrl.asStateFlow()

    class HomeScreenViewModelFactory(context: Context, patientId: String) : ViewModelProvider.Factory {
        private val context = context.applicationContext
        private val patientId = patientId
        // Use application context to avoid memory leaks
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return HomeScreenViewModel(context, patientId) as T
        }
    }

}