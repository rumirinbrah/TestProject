package com.jetnsync.testeragp9.network_simulator.retrofit

class MealRepository(
    private val mealApi: MealApi
) {
    suspend fun getCats() : CategoriesResponse{
        val cats = mealApi.getCategories()
        return cats
    }
}