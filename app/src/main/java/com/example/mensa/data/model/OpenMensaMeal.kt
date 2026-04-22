package com.example.mensa.data.model

import com.google.gson.annotations.SerializedName

data class OpenMensaMeal(
    @SerializedName("name") val name: String,
    @SerializedName("category") val category: String?,
    @SerializedName("notes") val notes: String?,
    @SerializedName("prices") val prices: OpenMensaPrices?,
    @SerializedName("pictureUrl") val pictureUrl: String?
)