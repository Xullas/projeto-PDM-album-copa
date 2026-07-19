package com.pdm.grupo2.albumfigurinhas.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pdm.grupo2.albumfigurinhas.data.repositories.StickerRepository
import com.pdm.grupo2.albumfigurinhas.ui.states.TeamUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class TeamViewModel @Inject constructor(
    private val repository: StickerRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<TeamUiState>(TeamUiState.Loading)
    val uiState: StateFlow<TeamUiState> = _uiState.asStateFlow()

    fun loadTeamData(countryId: String) {
        viewModelScope.launch {
            _uiState.value = TeamUiState.Loading
            try {
                val stickersDeferred = async { repository.getTeamStickers(countryId) }
                val countryDataDeferred = async { repository.getCountryData(countryId) }

                val stickers = stickersDeferred.await()
                val countryData = countryDataDeferred.await()

                if (stickers != null && countryData != null) {
                    _uiState.value = TeamUiState.Success(stickers, countryData)
                } else {
                    _uiState.value = TeamUiState.Error("Dados da seleção não encontrados.")
                }
            } catch (e: Exception) {
                _uiState.value = TeamUiState.Error(e.localizedMessage ?: "Erro desconhecido")
            }
        }
    }
}