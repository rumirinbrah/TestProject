package com.jetnsync.testeragp9.network_simulator.retrofit

import kotlinx.serialization.Serializable
import retrofit2.http.GET

interface MealApi {
    @GET("https://www.themealdb.com/api/json/v1/1/categories.php")
    suspend fun getCategories() : CategoriesResponse
}

@Serializable
data class Category(
    val idCategory : String,
    val strCategory : String,
    val strCategoryThumb : String,
    val strCategoryDescription : String,
)
@Serializable
data class CategoriesResponse(
    val categories : List<Category>
)

