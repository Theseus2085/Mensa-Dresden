package com.example.mensa.data.model

import com.google.gson.annotations.SerializedName

data class OpenMensaCanteen(
    @SerializedName("id") val id: Int,
    @SerializedName("name") val name: String,
    @SerializedName("city") val city: String?,
    @SerializedName("url") val url: String?
)