package com.example.mensa.repository

import com.example.mensa.data.api.OpenMensaApi
import com.example.mensa.data.model.OpenMensaCanteen
import com.example.mensa.data.model.OpenMensaDay
import com.example.mensa.ui.model.DayUi
import com.example.mensa.ui.model.MealUi
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import kotlin.datetime.LocalDate

class MensaRepository @Inject constructor(
    private val api: OpenMensaApi
) {

    /** Load meals for Monday‑Sunday of the given week */
    suspend fun getWeekMenu(canteenId: Int, monday: LocalDate): Result<List<DayUi>> {
        try {
            // Create a deferred for each day of the week
            val daysOfWeek = (0..6).map { monday.plusDays(it) }
            val deferredList = daysOfWeek.map { date ->
                // async {} runs on Dispatchers.Default by default in coroutineScope
                kotlinx.coroutines.async { api.getDays(canteenId, date.toString()) }
            }

            // Await all days
            val rawDays: List<List<OpenMensaDay>> = deferredList.map { it.await() }

            // Map to UI models
            val uiDays = daysOfWeek.mapIndexed { index, localDate ->
                val meals = rawDays[index].flatMap { it.meals }.map { m ->
                    MealUi(
                        name = m.name,
                        category = m.category ?: "",
                        notes = m.notes ?: "",
                        price = m.prices?.students?.let { "%.2f€".format(it) } ?: "?",
                        imageUrl = m.pictureUrl
                    )
                }
                DayUi(date = localDate, meals = meals)
            }
            return Result.success(uiDays)
        } catch (e: Exception) {
            return Result.exception(e)
        }
    }

    /** Search canteens – used for the toolbar spinner */
    suspend fun searchCanteens(query: String): Result<List<OpenMensaCanteen>> {
        return try {
            Result.success(api.searchCanteens(query))
        } catch (e: Exception) {
            Result.exception(e)
        }
    }
}