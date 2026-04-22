package com.example.mensa.ui.model

import kotlinx.datetime.LocalDate

data class DayUi(
    val date: LocalDate,
    val meals: List<MealUi>
)