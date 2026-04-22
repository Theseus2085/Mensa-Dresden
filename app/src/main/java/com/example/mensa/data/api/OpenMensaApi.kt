package com.example.mensa.data.api

import com.example.mensa.data.model.OpenMensaCanteen
import com.example.mensa.data.model.OpenMensaDay
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface OpenMensaApi {

    /** Search canteens – used to build the spinner list */
    @GET("canteens")
    suspend fun searchCanteens(@Query("q") query: String): List<OpenMensaCanteen>

    /** Get days for a specific canteen */
    @GET("canteens/{canteenId}/days")
    suspend fun getDays(
        @Path("canteenId") canteenId: Int,
        @Query("date") date: String   // yyyy-MM-dd
    ): List<OpenMensaDay>
}