package com.fit2081.xinqing34050418assignment3.data.patients

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.fit2081.xinqing34050418assignment3.data.ClinicianKey
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class ClinicianLoginViewModel(context: Context) : ViewModel() {

    val repository = PatientRepository(context = context)

    private val _clinicianKey = MutableStateFlow("")
    val clinicianKey: StateFlow<String> = _clinicianKey.asStateFlow()
    fun setClinicianKey(newKey: String) {
        _clinicianKey.value = newKey
    }

    private val _clinicianKeyError = MutableStateFlow(false)
    val clinicianKeyError: StateFlow<Boolean> = _clinicianKeyError.asStateFlow()
    fun setClinicianKeyError(newVal: Boolean) {
        _clinicianKeyError.value = newVal
    }

    fun checkClinicianKey(): Boolean {
        if (_clinicianKey.value == ClinicianKey.key){
            _clinicianKeyError.value = false
            return true
        }
        _clinicianKeyError.value = true
        return false
    }

    fun clearClinicianKey() {
        _clinicianKey.value = ""
        _clinicianKeyError.value = false
    }

    class ClinicianLoginViewModelFactory(context: Context) : ViewModelProvider.Factory {
        private val context = context.applicationContext
        override fun <T : ViewModel> create(modelClass: Class<T>): T =
            ClinicianLoginViewModel(context) as T
    }
}