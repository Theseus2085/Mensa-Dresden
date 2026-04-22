package com.example.mensa.data.model

import com.google.gson.annotations.SerializedName

data class OpenMensaDay(
    @SerializedName("date") val date: String,
    @SerializedName("meals") val meals: List<OpenMensaMeal>
)