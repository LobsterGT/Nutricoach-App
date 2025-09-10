package com.fit2081.xinqing34050418assignment3.data.patients

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.fit2081.xinqing34050418assignment3.data.Utils
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

class PatientViewModel(context: Context) : ViewModel() {

    val repository = PatientRepository(context = context)

    private val _patientId = MutableStateFlow("")
    val patientId: StateFlow<String> = _patientId.asStateFlow()
    fun setPatientId(newId: String) {
        _patientId.value = newId
    }

    private val _patientName = MutableStateFlow("")
    val patientName: StateFlow<String> = _patientName.asStateFlow()
    fun setPatientName(newName: String) {
        _patientName.value = newName
    }

    // Phone
    private val _phone = MutableStateFlow("")
    val phone: StateFlow<String> = _phone.asStateFlow()
    fun setPhone(newPhone: String) {
        _phone.value = newPhone
    }

    // Confirm Password
    private val _confirmPassword = MutableStateFlow("")
    val confirmPassword: StateFlow<String> = _confirmPassword.asStateFlow()
    fun setConfirmPassword(newConfirmPassword: String) {
        _confirmPassword.value = newConfirmPassword
    }

    private val _patientNameError = MutableStateFlow(false)
    val patientNameError: StateFlow<Boolean> = _patientNameError.asStateFlow()
    fun setPatientNameError(newError: Boolean) {
        _patientNameError.value = newError
    }

    // Patient ID Error
    private val _patientIdError = MutableStateFlow(false)
    val patientIdError: StateFlow<Boolean> = _patientIdError.asStateFlow()
    fun setPatientIdError(newError: Boolean) {
        _patientIdError.value = newError
    }

    // Confirm Password Error
    private val _confirmPasswordError = MutableStateFlow(false)
    val confirmPasswordError: StateFlow<Boolean> = _confirmPasswordError.asStateFlow()
    fun setInvalidConfirmPasswordError(newError: Boolean) {
        _confirmPasswordError.value = newError
    }

    // Invalid Password Error
    private val _invalidPasswordError = MutableStateFlow(false)
    val invalidPasswordError: StateFlow<Boolean> = _invalidPasswordError.asStateFlow()
    fun setInvalidPasswordError(newError: Boolean) {
        _invalidPasswordError.value = newError
    }

    // Invalid Phone Error
    private val _invalidPhoneError = MutableStateFlow(false)
    val invalidPhoneError: StateFlow<Boolean> = _invalidPhoneError.asStateFlow()
    fun setInvalidPhoneError(newError: Boolean) {
        _invalidPhoneError.value = newError
    }

    fun checkPatientId(): Boolean {
        if (_patientId.value == "") {
            return false
        }
        return true
    }

    fun checkPatientName(): Boolean {
        return _patientName.value.length >= 2
    }

    fun checkPhoneNumber(): Boolean {
        var aPatient: Patient
        // if patient Id not available return false
        // Use blocking call to retrieve patient by ID synchronously
        runBlocking {
            var aFlowPatient: Patient = repository.getPatientById(_patientId.value)
            aPatient = aFlowPatient
        }

        // Authentication checks
        if (aPatient == null) return false  // Patient ID doesn't exist
        if (aPatient.phoneNumber != _phone.value) return false  // phone number doesn't match

        return true  // phone number correct
    }

    fun checkConfirmPassword(): Boolean {
        if (_confirmPassword.value != _password.value) return false
        return true
    }

    fun checkPassword(): Boolean {
        return _password.value.length >= 8
    }


    fun validateRegistration(): Boolean {
        val isValidId = checkPatientId()
        val isValidName = checkPatientName()
        val isValidPhone = checkPhoneNumber()
        val isValidPassword = checkPassword()
        val isValidConfirm = checkConfirmPassword()

        // Update UI states (for displaying error messages)
        _patientIdError.value = !isValidId
        _patientNameError.value = !isValidName
        _invalidPhoneError.value = !isValidPhone
        _invalidPasswordError.value = !isValidPassword
        _confirmPasswordError.value = !isValidConfirm
        return isValidId && isValidName && isValidPhone && isValidPassword && isValidConfirm
    }

    fun clearRegistrationFields() {
        _patientId.value = ""
        _patientName.value = ""
        _phone.value = ""
        _password.value = ""
        _confirmPassword.value = ""
        _invalidPhoneError.value = false
        _patientIdError.value = false
        _patientNameError.value = false
        _invalidPasswordError.value = false
        _confirmPasswordError.value = false
    }

    val allUnregisteredPatients: Flow<List<Patient>> = repository.getUnregisteredPatients()
    suspend fun updatePatient() {
        val currentPatient = repository.getPatientById(_patientId.value)
        val updatedPatient = currentPatient.copy(patientName = _patientName.value, patientPassword = _password.value, hasRegistered = true)
        repository.updatePatient(updatedPatient)
    }

    val allRegisteredPatients: Flow<List<Patient>> = repository.getRegisteredPatients()

    init {
        loadPatientsFromCsv(context, "data.csv")
    }

    // Login Password
    private val _password = MutableStateFlow("")
    val password: StateFlow<String> = _password.asStateFlow()
    fun setPassword(newPassword: String) {
        _password.value = newPassword
    }

    fun clearLoginFields() {
        _patientId.value = ""
        _password.value = ""
        _patientIdError.value = false
        _invalidPasswordError.value = false
    }

    /**
     * Inserts a new patient into the database.
     *
     * This is a suspend function and should be called within
     * a coroutine or another suspend function.
     *
     * @param patient The [Patient] object to be inserted into the database.
     */
    suspend fun insert(patient: Patient) = repository.insertPatient(patient)

    fun loadPatientsFromCsv(context: Context, fileName: String) {
        val sharedPrefRead = context.getSharedPreferences("nutritrack_state", Context.MODE_PRIVATE)
        val sharedPrefEdit = context.getSharedPreferences("nutritrack_state", Context.MODE_PRIVATE).edit()
        val isDataLoaded = sharedPrefRead.getBoolean("isDataLoaded", false)
        viewModelScope.launch {
            //load data only when database is not loaded
            if (!isDataLoaded) {
                val patients = Utils.readCsvFromAssets(context, fileName) // Your own function
                patients.forEach { patient ->
                    repository.insertPatient(patient)
                }
                sharedPrefEdit.putBoolean("isDataLoaded", true).apply()
            }
        }
    }

    fun isAuthorized(patientId: String, patientPassword: String): Boolean {
        var aPatient: Patient
        var aPatientPassword: String?
        // Use blocking call to retrieve patient by ID synchronously
        runBlocking {
            var aFlowPatient: Patient = repository.getPatientById(patientId)
            var patientPassword: String? = repository.getPatientById(patientId).patientPassword
            // Commented code: if(aFlowPatient==null) return false
            aPatient = aFlowPatient
            aPatientPassword = patientPassword
        }
        // Authentication checks
        if (aPatient == null) return false  // Patient ID doesn't exist
        if (patientPassword != aPatientPassword) return false  // Password doesn't match

        return true  // Authentication successful
    }

    class PatientViewModelFactory(context: Context) : ViewModelProvider.Factory {
        private val context = context.applicationContext
        override fun <T : ViewModel> create(modelClass: Class<T>): T =
            PatientViewModel(context) as T
    }

}