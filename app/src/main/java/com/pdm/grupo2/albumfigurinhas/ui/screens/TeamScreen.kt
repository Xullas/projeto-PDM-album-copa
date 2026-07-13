package com.pdm.grupo2.albumfigurinhas.ui.screens

import android.annotation.SuppressLint
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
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
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.pdm.grupo2.albumfigurinhas.R
import com.pdm.grupo2.albumfigurinhas.data.models.Coach
import com.pdm.grupo2.albumfigurinhas.data.models.Player
import com.pdm.grupo2.albumfigurinhas.data.models.Sticker
import com.pdm.grupo2.albumfigurinhas.data.models.TeamInfo
import com.pdm.grupo2.albumfigurinhas.data.models.CountryData
import com.pdm.grupo2.albumfigurinhas.data.repositories.StickerRepository
import com.pdm.grupo2.albumfigurinhas.ui.components.StickerSlot

private data class ElencoFiltrado(
    val escudo: Sticker?,
    val tecnico: Coach?,
    val timeCompleto: TeamInfo?,
    val goleiro: Player?,
    val demaisJogadores: List<Player>
)

@SuppressLint("LocalContextResourcesRead", "DiscouragedApi")
@Composable
fun TeamScreen(
    countryId: String,
    onStickerSelect: (Sticker) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val repository = remember { StickerRepository(context) }
    val scrollState = rememberScrollState()

    val stickersState = produceState<List<Sticker>?>(initialValue = null, key1 = countryId) {
        value = repository.getTeamStickers(countryId)
    }

    val countryDataState = produceState<CountryData?>(initialValue = null, key1 = countryId) {
        value = repository.getCountryData(countryId)
    }

    val stickers = stickersState.value
    val countryData = countryDataState.value

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        if (stickers == null || countryData == null) {
            CircularProgressIndicator(color = Color(0xFF1E7A3E))
        } else {
            val elenco = remember(stickers) {
                val escudo = stickers.firstOrNull { it.positionTag.uppercase() == "ESCUDO" }
                val tecnico = stickers.firstOrNull { it.positionTag.uppercase() == "TÉCNICO" } as? Coach
                val timeCompleto = stickers
                    .filterIsInstance<TeamInfo>()
                    .firstOrNull { it.positionTag.uppercase() == "TIME" && it.isHorizontal }

                val jogadores = stickers.filterIsInstance<Player>()
                val goleiro = jogadores.firstOrNull { it.positionTag.uppercase() == "GOL" }
                val demaisJogadores = jogadores.filter { it.positionTag.uppercase() != "GOL" }

                ElencoFiltrado(escudo, tecnico, timeCompleto, goleiro, demaisJogadores)
            }

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFF111111))
            ) {
                AsyncImage(
                    model = countryData.bkgImageStr,
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop,
                    colorFilter = ColorFilter.tint(Color.Black.copy(alpha = 0.65f), BlendMode.Darken)
                )
            }
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(scrollState)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (elenco.escudo != null) {
                        StickerSlot(sticker = elenco.escudo, onStickerClick = onStickerSelect, modifier = Modifier.weight(1f))
                    } else {
                        Spacer(modifier = Modifier.weight(1f))
                    }

                    Column(
                        modifier = Modifier
                            .weight(2f)
                            .fillMaxWidth()
                            .background(Color.Black.copy(alpha = 0.6f))
                            .padding(vertical = 22.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(text = countryData.countryName.uppercase(), fontSize = 36.sp, fontWeight = FontWeight.Black, color = Color.White)
                        Spacer(modifier = Modifier.height(12.dp))

                        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            val quantTacas = remember(countryData.titlesCount) { countryData.titlesCount }
                            repeat(quantTacas) {
                                Image(
                                    painter = painterResource(R.drawable.ic_taca_copa),
                                    contentDescription = "Taça",
                                    modifier = Modifier.size(44.dp)
                                )
                            }
                        }
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.Bottom
                ) {
                    if (elenco.tecnico != null) {
                        StickerSlot(sticker = elenco.tecnico, onStickerClick = onStickerSelect, modifier = Modifier.weight(1f))
                    }

                    Column(modifier = Modifier.weight(2f).fillMaxHeight()) {
                        Box(
                            modifier = Modifier.fillMaxWidth().background(Color(0xFF1E7A3E), RoundedCornerShape(4.dp)).padding(vertical = 4.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(text = "BANDEIRA", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        }
                        Spacer(modifier = Modifier.height(6.dp))

                        val flagId = context.resources.getIdentifier(countryData.flagStr, "drawable", context.packageName)
                        if (flagId != 0) {
                            Image(
                                painter = painterResource(id = flagId),
                                contentDescription = "Bandeira Seleção",
                                modifier = Modifier.fillMaxWidth().aspectRatio(1.5f).clip(RoundedCornerShape(8.dp)).scale(0.95f),
                                contentScale = ContentScale.Fit
                            )
                        } else {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .weight(1f)
                                    .background(Color.Gray.copy(alpha = 0.2f), RoundedCornerShape(8.dp)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(text = "Bandeira não encontrada", color = Color.White.copy(alpha = 0.5f), fontSize = 12.sp)
                            }
                        }
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.Bottom
                ) {
                    if (elenco.goleiro != null) {
                        StickerSlot(sticker = elenco.goleiro, onStickerClick = onStickerSelect, modifier = Modifier.weight(1f))
                    }

                    Column(modifier = Modifier.weight(2f)) {
                        Box(
                            modifier = Modifier.fillMaxWidth().background(Color(0xFF1E7A3E), RoundedCornerShape(4.dp)).padding(vertical = 4.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(text = "TIME", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        }
                        Spacer(modifier = Modifier.height(6.dp))

                        if (elenco.timeCompleto != null) {
                            Box(
                                modifier = Modifier.fillMaxWidth().aspectRatio(1.5f).clip(RoundedCornerShape(8.dp)),
                                contentAlignment = Alignment.Center
                            ) {
                                AsyncImage(
                                    model = elenco.timeCompleto.imageUrl,
                                    contentDescription = "Time Completo",
                                    modifier = Modifier.fillMaxSize().rotate(90f).scale(1.3f),
                                    contentScale = ContentScale.Fit
                                )
                            }
                        }
                    }
                }

                val rows = elenco.demaisJogadores.chunked(3)
                rows.forEach { rowPlayers ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        rowPlayers.forEach { player ->
                            StickerSlot(sticker = player, onStickerClick = onStickerSelect, modifier = Modifier.weight(1f))
                        }
                        if (rowPlayers.size < 3) {
                            repeat(3 - rowPlayers.size) { Spacer(modifier = Modifier.weight(1f)) }
                        }
                    }
                }
            }
        }
    }
}