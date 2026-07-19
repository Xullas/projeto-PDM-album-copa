package com.pdm.grupo2.albumfigurinhas.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pdm.grupo2.albumfigurinhas.data.repositories.StickerRepository
import com.pdm.grupo2.albumfigurinhas.ui.states.TeamHistoryUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TeamHistoryViewModel @Inject constructor(
    private val repository: StickerRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<TeamHistoryUiState>(TeamHistoryUiState.Loading)
    val uiState: StateFlow<TeamHistoryUiState> = _uiState.asStateFlow()

    fun loadHistoryData(countryId: String) {
        viewModelScope.launch {
            _uiState.value = TeamHistoryUiState.Loading
            try {
                val data = repository.getCountryData(countryId)
                if (data != null) {
                    _uiState.value = TeamHistoryUiState.Success(data)
                } else {
                    _uiState.value = TeamHistoryUiState.Error("Informações históricas não encontradas.")
                }
            } catch (e: Exception) {
                _uiState.value = TeamHistoryUiState.Error(e.localizedMessage ?: "Erro desconhecido")
            }
        }
    }
}