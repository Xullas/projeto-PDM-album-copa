package com.pdm.grupo2.albumfigurinhas.ui.states

import com.pdm.grupo2.albumfigurinhas.data.models.CountryData

sealed interface TeamHistoryUiState {
    object Loading : TeamHistoryUiState
    data class Success(val countryData: CountryData) : TeamHistoryUiState
    data class Error(val message: String) : TeamHistoryUiState
}