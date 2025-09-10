package com.fit2081.xinqing34050418assignment3.data.NutriCoachTips

import android.content.Context
import com.fit2081.xinqing34050418assignment3.data.NutriTrackDatabase

class NutriCoachTipsRepository(context: Context){
    // Create an instance of the nutriCoachTips DAO
    private val nutriCoachTipsDao =
        NutriTrackDatabase.getDatabase(context).nutriCoachTipsDao()

    suspend fun insertTips(tips: NutriCoachTips) {
        nutriCoachTipsDao.insert(tips)
    }

    suspend fun getAllTipsByPatientId(patientId: String): List<NutriCoachTips> =
        nutriCoachTipsDao.getAllTipsByPatientId(patientId)
}
