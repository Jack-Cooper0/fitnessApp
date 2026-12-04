package org.insbaixcamp.fitnessapp.data

import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query

interface ExerciseDbApi {

    @GET("api/v1/exercises")
    fun getExercises(
        @Query("limit") limit: Int = 25,
        @Query("after") after: String? = null
    ): Call<ExerciseResponse>

}