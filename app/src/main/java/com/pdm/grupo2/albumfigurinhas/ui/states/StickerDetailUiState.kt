package com.pdm.grupo2.albumfigurinhas.ui.states

import com.pdm.grupo2.albumfigurinhas.data.models.CountryData
import com.pdm.grupo2.albumfigurinhas.data.models.Sticker

sealed interface StickerDetailUiState {
    object Loading : StickerDetailUiState
    data class Success(
        val sticker: Sticker,
        val countryData: CountryData
    ) : StickerDetailUiState
    data class Error(val message: String) : StickerDetailUiState
}