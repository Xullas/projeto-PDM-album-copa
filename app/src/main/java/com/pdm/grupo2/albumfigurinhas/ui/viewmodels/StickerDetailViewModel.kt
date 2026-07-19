package com.pdm.grupo2.albumfigurinhas.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pdm.grupo2.albumfigurinhas.data.repositories.StickerRepository
import com.pdm.grupo2.albumfigurinhas.ui.states.StickerDetailUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class StickerDetailViewModel @Inject constructor(
    private val repository: StickerRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<StickerDetailUiState>(StickerDetailUiState.Loading)
    val uiState: StateFlow<StickerDetailUiState> = _uiState.asStateFlow()

    fun loadStickerDetail(countryId: String, stickerId: String) {
        viewModelScope.launch {
            _uiState.value = StickerDetailUiState.Loading
            try {
                val stickerDeferred = async { repository.getPlayerSticker(countryId, stickerId) }
                val countryDataDeferred = async { repository.getCountryData(countryId) }

                val sticker = stickerDeferred.await()
                val countryData = countryDataDeferred.await()

                if (sticker != null && countryData != null) {
                    _uiState.value = StickerDetailUiState.Success(sticker, countryData)
                } else {
                    _uiState.value = StickerDetailUiState.Error("Detalhes da figurinha não encontrados.")
                }
            } catch (e: Exception) {
                _uiState.value = StickerDetailUiState.Error(e.localizedMessage ?: "Erro desconhecido")
            }
        }
    }
}