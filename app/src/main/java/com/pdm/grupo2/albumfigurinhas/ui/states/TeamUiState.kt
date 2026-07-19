package com.pdm.grupo2.albumfigurinhas.ui.states
import com.pdm.grupo2.albumfigurinhas.data.models.CountryData
import com.pdm.grupo2.albumfigurinhas.data.models.Sticker

sealed interface TeamUiState {
    object Loading : TeamUiState
    data class Success(
        val stickers: List<Sticker>,
        val countryData: CountryData
    ) : TeamUiState
    data class Error(val message: String) : TeamUiState
}