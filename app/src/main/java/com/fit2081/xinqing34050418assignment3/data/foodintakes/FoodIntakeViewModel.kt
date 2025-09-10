package com.fit2081.xinqing34050418assignment3.data.foodintakes;

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.launch

/**
 * ViewModel class for managing food intake data.
 * This class interacts with the FoodIntakeRepository to perform database operations
 * and provides data to the UI.
 *
 * @param context The application context.
 */
class FoodIntakeViewModel(context: Context, patientId: String) : ViewModel() {

    private val foodIntakeRepository: FoodIntakeRepository =
            FoodIntakeRepository(context)

    private val currentPatientId = patientId
    // define variable to store checkbox value and time
    // Time Fields
    private val _mealTime = MutableStateFlow("00:00")
    val mealTime: StateFlow<String> = _mealTime
    fun setMealTime(newValue: String) {
        _mealTime.value = newValue
    }

    private val _wakeTime = MutableStateFlow("00:00")
    val wakeTime: StateFlow<String> = _wakeTime
    fun setWakeTime(newValue: String) {
        _wakeTime.value = newValue
    }

    private val _sleepTime = MutableStateFlow("00:00")
    val sleepTime: StateFlow<String> = _sleepTime
    fun setSleepTime(newValue: String) {
        _sleepTime.value = newValue
    }

    // Checkboxes
    private val _fruits = MutableStateFlow(false)
    val fruits: StateFlow<Boolean> = _fruits
    fun setFruits(newValue: Boolean) {
        _fruits.value = newValue
    }

    private val _vegetables = MutableStateFlow(false)
    val vegetables: StateFlow<Boolean> = _vegetables
    fun setVegetables(newValue: Boolean) {
        _vegetables.value = newValue
    }

    private val _grains = MutableStateFlow(false)
    val grains: StateFlow<Boolean> = _grains
    fun setGrains(newValue: Boolean) {
        _grains.value = newValue
    }

    private val _redMeat = MutableStateFlow(false)
    val redMeat: StateFlow<Boolean> = _redMeat
    fun setRedMeat(newValue: Boolean) {
        _redMeat.value = newValue
    }

    private val _seafood = MutableStateFlow(false)
    val seafood: StateFlow<Boolean> = _seafood
    fun setSeafood(newValue: Boolean) {
        _seafood.value = newValue
    }

    private val _poultry = MutableStateFlow(false)
    val poultry: StateFlow<Boolean> = _poultry
    fun setPoultry(newValue: Boolean) {
        _poultry.value = newValue
    }

    private val _fish = MutableStateFlow(false)
    val fish: StateFlow<Boolean> = _fish
    fun setFish(newValue: Boolean) {
        _fish.value = newValue
    }

    private val _eggs = MutableStateFlow(false)
    val eggs: StateFlow<Boolean> = _eggs
    fun setEggs(newValue: Boolean) {
        _eggs.value = newValue
    }

    private val _nutsSeeds = MutableStateFlow(false)
    val nutsSeeds: StateFlow<Boolean> = _nutsSeeds
    fun setNutsSeeds(newValue: Boolean) {
        _nutsSeeds.value = newValue
    }

    // Persona
    private val _persona = MutableStateFlow("")
    val persona: StateFlow<String> = _persona
    fun setPersona(newValue: String) {
        _persona.value = newValue
    }

    private val _healthDevotee = MutableStateFlow(false)
    val healthDevotee: StateFlow<Boolean> = _healthDevotee
    fun setHealthDevotee(newValue: Boolean) {
        _healthDevotee.value = newValue
    }

    private val _mindfulEater = MutableStateFlow(false)
    val mindfulEater: StateFlow<Boolean> = _mindfulEater
    fun setMindfulEater(newValue: Boolean) {
        _mindfulEater.value = newValue
    }

    private val _wellnessStriver = MutableStateFlow(false)
    val wellnessStriver: StateFlow<Boolean> = _wellnessStriver
    fun setWellnessStriver(newValue: Boolean) {
        _wellnessStriver.value = newValue
    }

    private val _balanceSeeker = MutableStateFlow(false)
    val balanceSeeker: StateFlow<Boolean> = _balanceSeeker
    fun setBalanceSeeker(newValue: Boolean) {
        _balanceSeeker.value = newValue
    }

    private val _healthProcrastinator = MutableStateFlow(false)
    val healthProcrastinator: StateFlow<Boolean> = _healthProcrastinator
    fun setHealthProcrastinator(newValue: Boolean) {
        _healthProcrastinator.value = newValue
    }

    private val _foodCarefree = MutableStateFlow(false)
    val foodCarefree: StateFlow<Boolean> = _foodCarefree
    fun setFoodCarefree(newValue: Boolean) {
        _foodCarefree.value = newValue
    }

    //load foodintake from repository
    init{
        loadFoodIntake(patientId)
    }

    fun verifiedInput() : String?{
        //not selected persona
        if(_persona.value == ""){
            return "Please Select Persona."
        }
        //not selected food
        else if(_fruits.value == false && _vegetables.value == false && _grains.value == false && _redMeat.value == false && _seafood.value == false && _poultry.value == false && _fish.value == false && _eggs.value == false && _nutsSeeds.value == false){
            return "Please Select At Least 1 Food."
        }
        //meal time is before wake time
        if (_sleepTime.value < _wakeTime.value) {
            if (_mealTime.value >= _sleepTime.value && _mealTime.value < _wakeTime.value) {
                return "Meal Time Cannot Happen Before Wake Time." // meal is during sleep
            }
        } else {
            // Sleep crosses midnight
            if (_mealTime.value >= _sleepTime.value || _mealTime.value < _wakeTime.value) {
                return "Meal Time Cannot Happen Before Wake Time." // meal is during sleep
            }
        }
        return null
    }

    fun saveFoodIntake(){
        viewModelScope.launch {
            val currentFoodIntake: FoodIntake =
                FoodIntake(
                    patientId = currentPatientId,
                    canEatFruits = fruits.value,
                    canEatVegetables = vegetables.value,
                    canEatGrains = grains.value,
                    canEatPoultry = poultry.value,
                    canEatSeafood = seafood.value,
                    canEatEggs = eggs.value,
                    canEatFish = fish.value,
                    canEatNuts = nutsSeeds.value,
                    canEatRedMeat = redMeat.value,
                    patientPersona = persona.value,
                    mealTime = mealTime.value,
                    sleepTime = sleepTime.value,
                    wakeTime = wakeTime.value
                )
            if (hasFilledQuestionnaire(currentPatientId)){
                upsertFoodIntake(currentFoodIntake.copy(id = getFoodIntakeOnce(currentPatientId).id))
            }else{
                upsertFoodIntake((currentFoodIntake))
            }

        }
    }

    fun loadFoodIntake(patientId: String) {
        //load data into view model
        viewModelScope.launch {
                val currentFoodIntake = getFoodIntakeByPatientId(patientId)
                //load data if data exist, else do nothing
                currentFoodIntake
                    .filterNotNull()
                    .collect { foodIntake ->
                    // Assign each attribute from FoodIntake to the corresponding state
                    _mealTime.value = foodIntake.mealTime
                    _wakeTime.value = foodIntake.wakeTime
                    _sleepTime.value = foodIntake.sleepTime
                    _fruits.value = foodIntake.canEatFruits
                    _vegetables.value = foodIntake.canEatVegetables
                    _grains.value = foodIntake.canEatGrains
                    _redMeat.value = foodIntake.canEatRedMeat
                    _seafood.value = foodIntake.canEatSeafood
                    _poultry.value = foodIntake.canEatPoultry
                    _fish.value = foodIntake.canEatFish
                    _eggs.value = foodIntake.canEatEggs
                    _nutsSeeds.value = foodIntake.canEatNuts
                    _persona.value = foodIntake.patientPersona
                }
        }
    }

    /**
     * Flow of all food intake.
     */
    val allIntake: Flow<List<FoodIntake>> = foodIntakeRepository.allIntake;

    /**
     * Inserts a new food intake into the database.
     * @param foodIntake The food intake to be inserted.
     */
    fun insertFoodIntake(foodIntake: FoodIntake) {
        viewModelScope.launch { foodIntakeRepository.insert(foodIntake) }
    }

    suspend fun upsertFoodIntake(foodIntake: FoodIntake) = foodIntakeRepository.upsertFoodIntake(foodIntake)

    suspend fun hasFilledQuestionnaire(patientId: String): Boolean = foodIntakeRepository.hasFilledQuestionnaire(patientId)

    /**
     * Retrieves food intake for a specific patient ID.
     * @param patientId The ID of the patient.
     * @return A Flow emitting a list of food intake for the given patient ID.
     */
    fun getFoodIntakeByPatientId(patientId: String):
            Flow<FoodIntake> = foodIntakeRepository.getFoodIntakeByPatientId(patientId)

    suspend fun getFoodIntakeOnce(patientId: String):
            FoodIntake = foodIntakeRepository.getFoodIntakeOnce(patientId)

    class FoodIntakeViewModelFactory(context: Context, patientId: String) : ViewModelProvider.Factory {
        private val context = context.applicationContext
        private val patientId = patientId
        // Use application context to avoid memory leaks
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return FoodIntakeViewModel(context, patientId) as T
        }
    }
}
