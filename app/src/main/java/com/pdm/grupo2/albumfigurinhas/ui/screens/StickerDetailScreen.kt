package com.pdm.grupo2.albumfigurinhas.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.pdm.grupo2.albumfigurinhas.R
import com.pdm.grupo2.albumfigurinhas.data.models.Coach
import com.pdm.grupo2.albumfigurinhas.data.models.CountryData
import com.pdm.grupo2.albumfigurinhas.data.models.Player
import com.pdm.grupo2.albumfigurinhas.data.models.Sticker
import com.pdm.grupo2.albumfigurinhas.data.repositories.StickerRepository
import com.pdm.grupo2.albumfigurinhas.utils.toComposeColor

@Composable
fun StickerDetailScreen(
    countryId: String,
    stickerId: String,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val repository = remember { StickerRepository(context) }
    val scrollState = rememberScrollState()

    val stickerState = produceState<Sticker?>(initialValue = null, key1 = stickerId) {
        value = repository.getPlayerSticker(countryId, stickerId)
    }

    val countryDataState = produceState<CountryData?>(initialValue = null, key1 = countryId) {
        value = repository.getCountryData(countryId)
    }

    val sticker = stickerState.value
    val countryData = countryDataState.value

    val isStarPlayer = when (sticker) {
        is Player -> sticker.isStarPlayer
        is Coach -> sticker.isStarPlayer
        else -> false
    }

    val destaqueText = when (sticker) {
        is Player -> sticker.destaqueText
        is Coach -> sticker.destaqueText
        else -> null
    }

    val badgeRes = when (sticker) {
        is Player -> {
            if (sticker.badgeRes != null && sticker.badgeRes!! > 0) {
                sticker.badgeRes
            } else {
                if (sticker.positionTag.uppercase().contains("GOL")) {
                    R.drawable.ic_badge_goleiro
                } else {
                    R.drawable.ic_badge_jogador
                }
            }
        }
        is Coach -> if (sticker.badgeRes != null && sticker.badgeRes!! > 0) sticker.badgeRes else R.drawable.ic_badge_tecnico
        else -> null
    }

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        if (sticker == null || countryData == null) {
            CircularProgressIndicator(color = Color(0xFF1E7A3E))
        } else {
            val backgroundColors = listOf(
                countryData.primaryColor.toComposeColor(),
                countryData.secondaryColor.toComposeColor()
            )

            AsyncImage(
                model = countryData.bkgImageStr,
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        brush = androidx.compose.ui.graphics.Brush.verticalGradient(
                            colors = backgroundColors.map { it.copy(alpha = 0.80f) }
                        )
                    )
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(scrollState)
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {

                Row(
                    modifier = Modifier.fillMaxWidth().padding(top = 10.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.Top
                ) {

                    AsyncImage(
                        model = sticker.imageUrl,
                        contentDescription = sticker.name,
                        modifier = Modifier
                            .weight(1f)
                            .aspectRatio(0.75f)
                            .clip(RoundedCornerShape(12.dp)),
                        contentScale = ContentScale.Crop
                    )

                    Column(
                        modifier = Modifier
                            .weight(1.2f)
                            .background(Color(0xFF111111).copy(alpha = 0.70f), RoundedCornerShape(16.dp))
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Column {
                            Text(text = "NOME:", fontSize = 10.sp, color = Color.White.copy(alpha = 0.5f), fontWeight = FontWeight.Bold)
                            Text(text = sticker.name, fontSize = 14.sp, color = Color.White, fontWeight = FontWeight.Bold, lineHeight = 18.sp)
                        }
                        Column {
                            Text(text = "POSIÇÃO:", fontSize = 10.sp, color = Color.White.copy(alpha = 0.5f), fontWeight = FontWeight.Bold)
                            Text(text = sticker.positionTag, fontSize = 14.sp, color = Color.White, fontWeight = FontWeight.Bold)
                        }
                        Column {
                            Text(text = "FUNÇÃO:", fontSize = 10.sp, color = Color.White.copy(alpha = 0.5f), fontWeight = FontWeight.Bold)
                            Text(text = sticker.funcao, fontSize = 14.sp, color = Color.White, fontWeight = FontWeight.Bold)
                        }
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(text = "CAMISA:", fontSize = 10.sp, color = Color.White.copy(alpha = 0.5f), fontWeight = FontWeight.Bold)
                            Text(text = sticker.camisa, fontSize = 14.sp, color = Color.White, fontWeight = FontWeight.Bold)
                        }
                    }
                }

                if (isStarPlayer && destaqueText != null && badgeRes != null && badgeRes > 0) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color(0xFF111111).copy(alpha = 0.70f), RoundedCornerShape(16.dp))
                            .border(1.dp, Color(0xFF1E7A3E).copy(alpha = 0.3f), RoundedCornerShape(16.dp))
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Image(
                            painter = painterResource(id = badgeRes),
                            contentDescription = "Badge Destaque",
                            modifier = Modifier.size(90.dp).clip(RoundedCornerShape(8.dp)),
                            contentScale = ContentScale.Fit
                        )

                        Text(
                            text = destaqueText,
                            color = Color.White,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.weight(1f),
                            textAlign = TextAlign.Left
                        )
                    }
                }

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFF111111).copy(alpha = 0.70f), RoundedCornerShape(16.dp))
                        .padding(16.dp)
                ) {
                    Text(
                        text = "NÚMEROS NA TEMPORADA ATUAL",
                        color = Color.White,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(bottom = 16.dp)
                    )

                    val rows = when (sticker) {
                        is Player -> {
                            if (sticker.positionTag.uppercase() == "GOLEIRO" || sticker.positionTag.uppercase() == "GOL") {
                                listOf(
                                    "Jogos Disputados" to "${sticker.age}",
                                    "Gols Sofridos" to "${sticker.goals}",
                                    "Clean Sheets" to "${sticker.assists}"
                                )
                            } else if (sticker.positionTag.uppercase().contains("ZAG") || sticker.positionTag.uppercase().contains("LD") || sticker.positionTag.uppercase().contains("LE")) {
                                listOf(
                                    "Gols Marcados" to "${sticker.goals}",
                                    "Ações Defensivas" to "${sticker.assists}"
                                )
                            } else {
                                listOf(
                                    "Gols Marcados" to "${sticker.goals}",
                                    "Assistências" to "${sticker.assists}"
                                )
                            }
                        }
                        is Coach -> listOf(
                            "Nacionalidade" to sticker.nationality,
                            "Esquema Tático" to sticker.tacticalSchema,
                            "Vitórias" to "${sticker.worldCupsWon}"
                        )
                        else -> emptyList()
                    }

                    rows.forEach { (label, value) ->
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(text = label, color = Color.White, fontSize = 14.sp, modifier = Modifier.weight(1f))
                            Text(text = value, color = Color.White.copy(alpha = 0.8f), fontSize = 14.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}