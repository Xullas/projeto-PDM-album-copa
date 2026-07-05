package com.pdm.grupo2.albumfigurinhas.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pdm.grupo2.albumfigurinhas.R
import com.pdm.grupo2.albumfigurinhas.data.models.Coach
import com.pdm.grupo2.albumfigurinhas.data.models.Player
import com.pdm.grupo2.albumfigurinhas.data.models.Sticker

@Composable
fun StickerDetailScreen(
    sticker: Sticker,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()

    val countryAcronym = when (sticker) {
        is Player -> "BRA"
        is Coach -> "BRA"
        else -> "BRA"
    }

    val backgroundColors = when (countryAcronym) {
        "BRA" -> listOf(
            Color(0xFF009B3A),
            Color(0xFFFED100)
        )
        "ARG" -> listOf(
            Color(0xFF74ACDF),
            Color(0xFFFFFFFF)
        )
        else -> listOf(
            Color(0xFF111111),
            Color(0xFF222222)
        )
    }

    val nomeCompleto = when (sticker) {
        is Player -> if (sticker.name == "Vini Jr") "Vinícius José Paixão de Oliveira Júnior" else sticker.name
        else -> sticker.name
    }

    val posicao = when (sticker) {
        is Player -> sticker.positionTag
        else -> "TÉCNICO"
    }

    val funcao = when (sticker) {
        is Player -> when (sticker.positionTag) {
            "GOL" -> "Goleiro"
            "ZAG", "LAT" -> "Defensor"
            "MEI" -> "Meio-Campista"
            else -> "Atacante"
        }
        else -> "Treinador CBF"
    }

    val camisa = when (sticker) {
        is Player -> when (sticker.name) {
            "Vini Jr" -> "7"
            "Alisson" -> "1"
            "Marquinhos" -> "4"
            else -> "10"
        }
        else -> "N/A"
    }

    val destaqueDescricao = when (sticker) {
        is Player -> if (sticker.isStarPlayer) "Artilheiro e campeão no Real Madrid" else null
        is Coach -> if (sticker.isLegendary) "Estrategista lendário e multicampeão" else null
        else -> null
    }

    Box(modifier = modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.bkg_teamscreen_bra),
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

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.2f))
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 10.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.Top
            ) {

                Image(
                    painter = painterResource(id = sticker.imageRes),
                    contentDescription = nomeCompleto,
                    modifier = Modifier
                        .weight(1f)
                        .aspectRatio(0.75f)
                        .clip(RoundedCornerShape(12.dp)),
                    contentScale = ContentScale.FillWidth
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
                        Text(text = nomeCompleto, fontSize = 14.sp, color = Color.White, fontWeight = FontWeight.Bold, lineHeight = 18.sp)
                    }
                    Column {
                        Text(text = "POSIÇÃO:", fontSize = 10.sp, color = Color.White.copy(alpha = 0.5f), fontWeight = FontWeight.Bold)
                        Text(text = funcao, fontSize = 14.sp, color = Color.White, fontWeight = FontWeight.Bold)
                    }
                    Column {
                        Text(text = "FUNÇÃO:", fontSize = 10.sp, color = Color.White.copy(alpha = 0.5f), fontWeight = FontWeight.Bold)
                        Text(text = funcao, fontSize = 14.sp, color = Color.White, fontWeight = FontWeight.Bold)
                    }
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = "CAMISA:", fontSize = 10.sp, color = Color.White.copy(alpha = 0.5f), fontWeight = FontWeight.Bold)
                        Text(text = camisa, fontSize = 14.sp, color = Color.White, fontWeight = FontWeight.Bold)
                    }
                }
            }

            val badgeIcon = when (sticker) {
                is Player -> sticker.badgeRes
                is Coach -> sticker.badgeRes
                else -> null
            }

            if (destaqueDescricao != null && badgeIcon != null) {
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
                        painter = painterResource(id = badgeIcon),
                        contentDescription = "Badge Destaque Expandido",
                        modifier = Modifier
                            .size(82.dp)
                            .clip(RoundedCornerShape(8.dp)),
                        contentScale = ContentScale.Fit
                    )

                    Text(
                        text = destaqueDescricao,
                        color = Color.White,
                        fontSize = 15.sp,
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
                    text = "NÚMEROS NA ATUAL TEMPORADA (2025/2026)",
                    color = Color.White,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                Row(modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)) {
                    Text(text = "Estatística", color = Color.White.copy(alpha = 0.6f), fontSize = 14.sp, fontWeight = FontWeight.Medium, modifier = Modifier.weight(1f))
                    Text(text = "Total na Temporada", color = Color.White.copy(alpha = 0.6f), fontSize = 14.sp, fontWeight = FontWeight.Medium)
                }

                Spacer(modifier = Modifier.height(1.dp).fillMaxWidth().background(Color.White.copy(alpha = 0.1f)))

                val rows = when (sticker) {
                    is Player -> listOf(
                        "Jogos" to "36 partidas (La Liga)",
                        "Gols" to "${sticker.goals} gols",
                        "Assistências" to "${sticker.assists} assistências"
                    )
                    is Coach -> listOf(
                        "Nacionalidade" to sticker.nationality,
                        "Esquema Tático" to sticker.tacticalSchema,
                        "Títulos na Copa" to "${sticker.worldCupsWon} mundiais"
                    )
                    else -> emptyList()
                }

                rows.forEach { (label, value) ->
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = label, color = Color.White, fontSize = 15.sp, modifier = Modifier.weight(1f))
                        Text(text = value, color = Color.White.copy(alpha = 0.8f), fontSize = 15.sp)
                    }
                }
            }
        }
    }
}