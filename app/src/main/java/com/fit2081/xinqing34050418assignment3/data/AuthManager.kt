package com.fit2081.xinqing34050418assignment3.data

import android.content.Context
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf

object AuthManager {
    val patient_Id: MutableState<String?> = mutableStateOf(null)

    // login to the userId
    fun login(userId: String, context: Context) {
        patient_Id.value = userId
        val sharedPrefEdit = context.getSharedPreferences("nutritrack_state", Context.MODE_PRIVATE).edit()
        sharedPrefEdit.putString("loggedInUserId", userId).apply()
    }

    // try check if there's existing login
    fun login(context: Context) {
        val sharedPrefRead = context.getSharedPreferences("nutritrack_state", Context.MODE_PRIVATE)
        val loggedInUserId = sharedPrefRead.getString("loggedInUserId", null)
        if(loggedInUserId != null){
            patient_Id.value = loggedInUserId
        }
    }

    fun logout(context: Context) {
        patient_Id.value = null
        val sharedPrefEdit = context.getSharedPreferences("nutritrack_state", Context.MODE_PRIVATE).edit()
        sharedPrefEdit.putString("loggedInUserId", null).apply()
    }

    fun getUserId(): String? {
        return patient_Id.value
    }
}