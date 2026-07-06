package com.pdm.grupo2.albumfigurinhas.data.models

import android.content.Context
import com.pdm.grupo2.albumfigurinhas.utils.getDrawableId

data class TeamHistoryFirebase(
    val acronym: String = "",
    val countryName: String = "",
    val continent: String = "",
    val flagStr: String = "",
    val historyText: String = "",
    val population: String = "",
    val area: String = "",
    val capital: String = "",
    val officialLanguage: String = "",
    val currency: String = "",
    val gdp: String = "",
    val curiosity: String = ""
) {
    fun toTeamHistory(context: Context): TeamHistory {
        return TeamHistory(
            acronym = acronym,
            countryName = countryName,
            continent = continent,
            flagRes = context.getDrawableId(flagStr),
            historyText = historyText,
            population = population,
            area = area,
            capital = capital,
            officialLanguage = officialLanguage,
            currency = currency,
            gdp = gdp,
            curiosity = curiosity
        )
    }
}