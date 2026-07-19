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
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush.Companion.verticalGradient
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import coil.compose.AsyncImage
import com.pdm.grupo2.albumfigurinhas.R
import com.pdm.grupo2.albumfigurinhas.data.models.Coach
import com.pdm.grupo2.albumfigurinhas.data.models.ElencoFiltrado
import com.pdm.grupo2.albumfigurinhas.data.models.Player
import com.pdm.grupo2.albumfigurinhas.data.models.Sticker
import com.pdm.grupo2.albumfigurinhas.data.models.TeamInfo
import com.pdm.grupo2.albumfigurinhas.ui.components.StickerSlot
import com.pdm.grupo2.albumfigurinhas.ui.states.TeamUiState
import com.pdm.grupo2.albumfigurinhas.ui.viewmodels.TeamViewModel
import com.pdm.grupo2.albumfigurinhas.utils.toComposeColor

@SuppressLint("LocalContextResourcesRead", "DiscouragedApi", "ConfigurationScreenWidthHeight")
@Composable
fun TeamScreen(
    countryId: String,
    onStickerSelect: (Sticker) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: TeamViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val scrollState = rememberScrollState()

    val configuration = LocalConfiguration.current
    val isTablet = configuration.screenWidthDp >= 600

    LaunchedEffect(countryId) {
        viewModel.loadTeamData(countryId)
    }

    val uiState by viewModel.uiState.collectAsState()

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        when (val state = uiState) {
            is TeamUiState.Loading -> {
                CircularProgressIndicator(color = Color(0xFF1E7A3E))
            }
            is TeamUiState.Error -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(text = state.message, color = Color.White, fontWeight = FontWeight.Bold)
                }
            }
            is TeamUiState.Success -> {
                val stickers = state.stickers
                val countryData = state.countryData

                val backgroundColors = remember(countryData) {
                    listOf(
                        countryData.primaryColor.toComposeColor(),
                        countryData.secondaryColor.toComposeColor()
                    )
                }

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

                Box(modifier = Modifier.fillMaxSize()) {
                    AsyncImage(
                        model = countryData.bkgImageStr,
                        contentDescription = null,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop,
                    )

                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                brush = verticalGradient(
                                    colors = backgroundColors.map { it.copy(alpha = 0.80f) }
                                )
                            )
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
                            StickerSlot(sticker = elenco.escudo, onStickerClick = onStickerSelect, badgeColor = backgroundColors.first(), modifier = Modifier.weight(1f))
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
                            Text(text = countryData.countryName.uppercase(), fontSize = if (isTablet) 56.sp else 36.sp, fontWeight = FontWeight.Black, color = Color.White)
                            Spacer(modifier = Modifier.height(12.dp))

                            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                val quantTacas = remember(countryData.titlesCount) { countryData.titlesCount }
                                repeat(quantTacas) { index ->
                                    val tacaRes = if (countryData.countryName.uppercase() == "BRASIL" && index < 3) {
                                        R.drawable.ic_taca_copa_antiga
                                    } else {
                                        R.drawable.ic_taca_copa
                                    }

                                    Image(
                                        painter = painterResource(id = tacaRes),
                                        contentDescription = "Taça Copa do Mundo",
                                        modifier = Modifier.size(if (isTablet) 100.dp else 44.dp)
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
                            StickerSlot(sticker = elenco.tecnico, onStickerClick = onStickerSelect, badgeColor = backgroundColors.first(), modifier = Modifier.weight(1f))
                        }

                        Column(modifier = Modifier.weight(2f).fillMaxHeight().offset(y = if (isTablet) (-8).dp else 0.dp)) {
                            Box(
                                modifier = Modifier.fillMaxWidth()
                                    .background(backgroundColors.first(), RoundedCornerShape(4.dp))
                                    .padding(vertical = 4.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(text = "BANDEIRA", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold,
                                    style = TextStyle(
                                        shadow = Shadow(
                                            color = Color.Black.copy(alpha = 0.8f),
                                            offset = Offset(2f, 2f),
                                            blurRadius = 4f
                                        )
                                    ))
                            }
                            Spacer(modifier = Modifier.height(6.dp))

                            val flagId = context.resources.getIdentifier(countryData.flagStr, "drawable", context.packageName)
                            if (flagId != 0) {
                                Image(
                                    painter = painterResource(id = flagId),
                                    contentDescription = "Bandeira Seleção",
                                    modifier = Modifier.fillMaxWidth().aspectRatio(1.5f).clip(RoundedCornerShape(8.dp)).scale(0.95f)
                                        .clickable(enabled = elenco.escudo != null) {
                                            elenco.escudo?.let { onStickerSelect(it) }
                                        },
                                    contentScale = ContentScale.Fit
                                )
                            } else {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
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
                            StickerSlot(sticker = elenco.goleiro, onStickerClick = onStickerSelect, badgeColor = backgroundColors.first(), modifier = Modifier.weight(1f))
                        }

                        Column(modifier = Modifier.weight(2f).offset(y = if (isTablet) (-8).dp else 0.dp)) {
                            Box(
                                modifier = Modifier.fillMaxWidth().background(backgroundColors.first(), RoundedCornerShape(4.dp)).padding(vertical = 4.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(text = "TIME", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold,
                                    style = TextStyle(
                                        shadow = Shadow(
                                            color = Color.Black.copy(alpha = 0.8f),
                                            offset = Offset(2f, 2f),
                                            blurRadius = 4f
                                        )
                                    ))
                            }
                            Spacer(modifier = Modifier.height(6.dp))

                            if (elenco.timeCompleto != null) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .aspectRatio(1.5f)
                                        .clip(RoundedCornerShape(8.dp))
                                        .clickable { onStickerSelect(elenco.timeCompleto) },
                                    contentAlignment = Alignment.Center
                                ) {
                                    AsyncImage(
                                        model = elenco.timeCompleto.imageUrl,
                                        contentDescription = "Time Completo",
                                        modifier = Modifier.fillMaxSize()
                                            .scale(1.3f)
                                            .rotate(90f),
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
                                StickerSlot(sticker = player, onStickerClick = onStickerSelect, badgeColor = backgroundColors.first(), modifier = Modifier.weight(1f))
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
}