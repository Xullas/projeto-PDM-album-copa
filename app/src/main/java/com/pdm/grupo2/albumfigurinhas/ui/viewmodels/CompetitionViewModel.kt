package com.pdm.grupo2.albumfigurinhas.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pdm.grupo2.albumfigurinhas.data.repositories.StickerRepository
import com.pdm.grupo2.albumfigurinhas.ui.states.CompetitionUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CompetitionViewModel @Inject constructor(
    private val repository: StickerRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<CompetitionUiState>(CompetitionUiState.Loading)
    val uiState: StateFlow<CompetitionUiState> = _uiState.asStateFlow()

    fun loadCuriosities() {
        viewModelScope.launch {
            _uiState.value = CompetitionUiState.Loading
            try {
                val curiosities = repository.getAllCuriosities()
                _uiState.value = CompetitionUiState.Success(curiosities)
            } catch (e: Exception) {
                _uiState.value = CompetitionUiState.Error(e.localizedMessage ?: "Erro ao carregar curiosidades")
            }
        }
    }
}