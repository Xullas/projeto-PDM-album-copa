package com.pdm.grupo2.albumfigurinhas.ui.screens

import android.annotation.SuppressLint
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalLocale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import coil.compose.AsyncImage
import com.pdm.grupo2.albumfigurinhas.R
import com.pdm.grupo2.albumfigurinhas.ui.viewmodels.MemoryGameViewModel
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

@SuppressLint("ConfigurationScreenWidthHeight")
@Composable
fun MemoryGameScreen(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: MemoryGameViewModel = hiltViewModel()
) {
    val cards by viewModel.cards.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()

    val configuration = LocalConfiguration.current
    val isTablet = configuration.screenWidthDp >= 600

    var selectedCardsIndices by remember { mutableStateOf<List<Int>>(emptyList()) }
    var movesCount by remember { mutableIntStateOf(0) }
    var secondsElapsed by remember { mutableIntStateOf(0) }
    var isGameOver by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        if (cards.isEmpty()) {
            viewModel.startNewGame()
        }
    }

    LaunchedEffect(key1 = isGameOver, key2 = cards.isNotEmpty()) {
        if (cards.isNotEmpty() && !isGameOver) {
            while (true) {
                delay(1000.milliseconds)
                secondsElapsed++
            }
        }
    }

    LaunchedEffect(key1 = selectedCardsIndices) {
        if (selectedCardsIndices.size == 2) {
            val firstIndex = selectedCardsIndices[0]
            val secondIndex = selectedCardsIndices[1]

            if (cards[firstIndex].sticker.id == cards[secondIndex].sticker.id) {
                val updated = cards.mapIndexed { index, card ->
                    if (index == firstIndex || index == secondIndex) {
                        card.copy(isMatched = true)
                    } else card
                }
                viewModel.updateCards(updated)

                if (updated.all { it.isMatched }) {
                    isGameOver = true
                }
            } else {
                delay(1000.milliseconds)
                val updated = cards.mapIndexed { index, card ->
                    if (index == firstIndex || index == secondIndex) {
                        card.copy(isFlipped = false)
                    } else card
                }
                viewModel.updateCards(updated)
            }
            selectedCardsIndices = emptyList()
            movesCount++
        }
    }

    Box(
        modifier = modifier.fillMaxSize()
    ) {
        Image(
            painter = painterResource(id = R.drawable.bkg_inicial_jogo_memoria),
            contentDescription = null,
            modifier = Modifier.matchParentSize(),
            contentScale = ContentScale.Crop
        )

        if (isLoading || cards.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = Color(0xFF1E7A3E))
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(top = 16.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "JOGO DA MEMÓRIA",
                        color = Color.White,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Black
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.Black.copy(alpha = 0.8f), RoundedCornerShape(16.dp))
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(text = "Tempo", color = Color.White.copy(alpha = 0.5f), fontSize = 12.sp)
                        Text(
                            text = String.format(LocalLocale.current.platformLocale, "%02d:%02d", secondsElapsed / 60, secondsElapsed % 60),
                            color = Color.White,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(text = "Jogadas", color = Color.White.copy(alpha = 0.5f), fontSize = 12.sp)
                        Text(
                            text = "$movesCount",
                            color = Color.White,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))

                LazyVerticalGrid(
                    columns = GridCells.Fixed(3),
                    modifier = Modifier.weight(1f),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(cards) { card ->
                        val cardIndex = cards.indexOf(card)

                        Box(
                            modifier = Modifier
                                .aspectRatio(0.75f)
                                .clip(RoundedCornerShape(12.dp))
                                .background(Color.Black.copy(alpha = 0.85f))
                                .clickable(
                                    enabled = !card.isFlipped && !card.isMatched &&
                                            selectedCardsIndices.size < 2 &&
                                            !selectedCardsIndices.contains(cardIndex)
                                ) {
                                    val updated = cards.mapIndexed { index, c ->
                                        if (index == cardIndex) c.copy(isFlipped = true) else c
                                    }
                                    viewModel.updateCards(updated)
                                    selectedCardsIndices = selectedCardsIndices + cardIndex
                                },
                            contentAlignment = Alignment.Center
                        ) {
                            if (card.isFlipped || card.isMatched) {
                                AsyncImage(
                                    model = card.sticker.imageUrl,
                                    contentDescription = card.sticker.name,
                                    modifier = Modifier.fillMaxSize(),
                                    contentScale = ContentScale.Crop
                                )
                            } else {
                                Image(
                                    painter = painterResource(id = R.drawable.ic_taca_copa),
                                    contentDescription = "Verso da carta",
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .scale(1.3f)
                                        .offset(y = if (isTablet) (-10).dp else (-5).dp),
                                    contentScale = ContentScale.Crop
                                )
                            }
                        }
                    }
                }
            }
        }

        if (isGameOver) {
            AlertDialog(
                onDismissRequest = { },
                confirmButton = {
                    TextButton(
                        onClick = {
                            isGameOver = false
                            movesCount = 0
                            secondsElapsed = 0
                            selectedCardsIndices = emptyList()
                            viewModel.startNewGame()
                        }
                    ) {
                        Text(text = "Jogar Novamente", color = Color(0xFF1E7A3E), fontWeight = FontWeight.Bold)
                    }
                },
                dismissButton = {
                    TextButton(onClick = { onBackClick() }) {
                        Text(text = "Sair", color = Color.White.copy(alpha = 0.6f))
                    }
                },
                title = {
                    Text(text = "Parabéns!", fontWeight = FontWeight.Black, color = Color.White)
                },
                text = {
                    Text(
                        text = "Você completou o álbum de memórias!\n\nTempo: ${String.format(LocalLocale.current.platformLocale, "%02d:%02d", secondsElapsed / 60, secondsElapsed % 60)}\nJogadas: $movesCount",
                        color = Color.White.copy(alpha = 0.9f),
                        fontSize = 16.sp
                    )
                },
                containerColor = Color.Black.copy(alpha = 0.8f),
                tonalElevation = 0.dp,
                shape = RoundedCornerShape(24.dp)
            )
        }
    }
}