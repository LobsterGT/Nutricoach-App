package com.fit2081.xinqing34050418assignment3.data.network

import retrofit2.Response

class FruitsRepository {
    private val fruitApiService = FruitAPIService.create()

    suspend fun getFruitDetails(fruitName: String): ResponseModel? {
        val response: Response<ResponseModel> = fruitApiService.getFruitDetails(fruitName)
        return if (response.isSuccessful) {
            response.body()
        } else{
            null
        }
    }
}