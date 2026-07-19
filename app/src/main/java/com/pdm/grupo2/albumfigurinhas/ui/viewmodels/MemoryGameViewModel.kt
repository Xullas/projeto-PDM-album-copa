package com.pdm.grupo2.albumfigurinhas.ui.viewmodels

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import coil.imageLoader
import coil.request.ImageRequest
import com.pdm.grupo2.albumfigurinhas.data.models.MemoryCard
import com.pdm.grupo2.albumfigurinhas.data.models.Sticker
import com.pdm.grupo2.albumfigurinhas.data.repositories.StickerRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MemoryGameViewModel @Inject constructor(
    private val repository: StickerRepository,
    @ApplicationContext private val context: Context
) : ViewModel() {

    private val _cards = MutableStateFlow<List<MemoryCard>>(emptyList())
    val cards: StateFlow<List<MemoryCard>> = _cards.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val allCountries = listOf(
        "brasil", "argentina", "franca", "espanha", "portugal",
        "holanda", "mexico", "colombia", "equador"
    )

    fun startNewGame() {
        viewModelScope.launch {
            _isLoading.value = true
            _cards.value = emptyList()

            val chosenCountries = allCountries.shuffled().take(6)
            val teamsData = repository.getMultipleTeamsStickers(chosenCountries)

            val chosenPlayers = mutableListOf<Sticker>()

            for (teamPair in teamsData) {
                val stickersList = teamPair.second

                val validPlayersPool = stickersList.filter { sticker ->
                    val idStr = sticker.id.trim()
                    val apenasNumeroStr = idStr.dropWhile { it.isLetter() || it == '_' }
                    val numeroCard = apenasNumeroStr.toIntOrNull()
                    val ehEscudoOuTecnico = numeroCard == 2 || numeroCard == 4
                    !ehEscudoOuTecnico
                }

                if (validPlayersPool.isNotEmpty()) {
                    chosenPlayers.add(validPlayersPool.shuffled().first())
                }
            }

            val finalPool = chosenPlayers.take(6)

            if (finalPool.isNotEmpty()) {
                val imageLoader = context.imageLoader
                finalPool.forEach { player ->
                    if (player.imageUrl.isNotEmpty()) {
                        val request = ImageRequest.Builder(context)
                            .data(player.imageUrl)
                            .build()
                        imageLoader.enqueue(request)
                    }
                }

                _cards.value = (finalPool + finalPool).shuffled().mapIndexed { index, sticker ->
                    MemoryCard(id = index, sticker = sticker)
                }
            }
            _isLoading.value = false
        }
    }

    fun updateCards(newCards: List<MemoryCard>) {
        _cards.value = newCards
    }
}