package com.fit2081.xinqing34050418assignment3.data.network

data class ResponseModel(
    val name: String,
    val family: String,
    val nutritions: Nutrition
)

data class Nutrition(
    val calories: Double,
    val fat: Double,
    val sugar: Double,
    val carbohydrates: Double,
    val protein: Double
)
