package com.example.mensa.data.model

import com.google.gson.annotations.SerializedName

data class OpenMensaPrices(
    @SerializedName("students") val students: Double?,
    @SerializedName("employees") val employees: Double?,
    @SerializedName("guests") val guests: Double?
)