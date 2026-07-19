package com.pdm.grupo2.albumfigurinhas.ui.states

import com.pdm.grupo2.albumfigurinhas.data.models.WorldCupCuriosity

sealed interface CompetitionUiState {
    object Loading : CompetitionUiState
    data class Success(val curiosities: List<WorldCupCuriosity>) : CompetitionUiState
    data class Error(val message: String) : CompetitionUiState
}