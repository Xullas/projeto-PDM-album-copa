package com.pdm.grupo2.albumfigurinhas.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pdm.grupo2.albumfigurinhas.R
import com.pdm.grupo2.albumfigurinhas.data.models.Coach
import com.pdm.grupo2.albumfigurinhas.data.models.Player
import com.pdm.grupo2.albumfigurinhas.data.models.Sticker
import com.pdm.grupo2.albumfigurinhas.data.models.TeamInfo
import com.pdm.grupo2.albumfigurinhas.ui.components.StickerSlot

@Composable
fun TeamScreen(
    onStickerSelect: (Sticker) -> Unit,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()

    val escudo = TeamInfo("b1", "Brasil", "ESCUDO", R.drawable.st_bra_escudo)
    val tecnico = Coach("b2", "Carlo Ancelotti", "TÉCNICO", R.drawable.st_bra_tec_ancelotti, isLegendary = true, badgeRes = R.drawable.ic_taca_copa, nationality = "Itália", worldCupsWon = 0, tacticalSchema = "4-3-3")
    val timeCompleto = TeamInfo("b3", "Seleção Brasileira", "TIME", R.drawable.st_bra_time, isHorizontal = true)

    val jogadores = listOf(
        Player("b4", "Alisson", "GOL", R.drawable.st_bra_jg_alisson, isStarPlayer = true, badgeRes = R.drawable.ic_taca_copa, age = 33, goals = 0, assists = 0, currentClub = "Liverpool"),
        Player("b5", "Marquinhos", "ZAG", R.drawable.st_bra_jg_marquinhos, age = 32, goals = 7, assists = 1, currentClub = "PSG"),
        Player("b6", "G. Magalhães", "ZAG", R.drawable.st_bra_jg_g_magalhaes, age = 28, goals = 2, assists = 0, currentClub = "Arsenal"),
        Player("b7", "Vini Jr", "PE", R.drawable.st_bra_jr_vini_jr, isStarPlayer = true, badgeRes = R.drawable.ic_taca_copa, age = 25, goals = 15, assists = 20, currentClub = "Real Madrid"),
        Player("b8", "Casemiro", "MEI", R.drawable.st_bra_jg_casemiro, age = 34, goals = 8, assists = 4, currentClub = "Manchester United"),
        Player("b9", "Lucas Paquetá", "MEI", R.drawable.st_bra_jd_paqueta, age = 28, goals = 11, assists = 13, currentClub = "West Ham")
    )

    Box(modifier = modifier.fillMaxSize()) {

        Image(
            painter = painterResource(id = R.drawable.bkg_teamscreen_bra),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop,
            colorFilter = ColorFilter.tint(Color.Black.copy(alpha = 0.65f), BlendMode.Darken)
        )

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
                StickerSlot(sticker = escudo, onStickerClick = onStickerSelect, modifier = Modifier.weight(1f))

                Column(
                    modifier = Modifier.weight(2f)
                        .fillMaxWidth()
                        .background(Color.Black.copy(alpha = 0.6f))
                        .padding(top = 22.dp, bottom = 22.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(text = "BRASIL", fontSize = 36.sp, fontWeight = FontWeight.Black, color = Color.White)

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        repeat(3) {
                            Image(
                                painter = painterResource(id = R.drawable.ic_taca_copa_antiga),
                                contentDescription = "Jules Rimet",
                                modifier = Modifier.size(40.dp)
                            )
                        }
                        repeat(2) {
                            Image(
                                painter = painterResource(id = R.drawable.ic_taca_copa),
                                contentDescription = "Taça FIFA",
                                modifier = Modifier.size(44.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(text = "BRA", fontSize = 20.sp, color = Color.White)
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.Bottom
            ) {
                StickerSlot(sticker = tecnico, onStickerClick = onStickerSelect, modifier = Modifier.weight(1f))

                Column(modifier = Modifier.weight(2f)
                                 .fillMaxHeight()) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color(0xFF1E7A3E), RoundedCornerShape(4.dp))
                            .padding(vertical = 4.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = "BANDEIRA", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    }
                    Spacer(modifier = Modifier.height(6.dp))

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(1.5f)
                            .clip(RoundedCornerShape(8.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.flag_brasil),
                            contentDescription = "Bandeira Seleção",
                            modifier = Modifier.fillMaxSize()
                                                .scale(0.95f),
                            contentScale = ContentScale.Fit
                        )
                    }
                }
            }

            val goleiro = jogadores.firstOrNull()
            val demaisJogadores = jogadores.drop(1)

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.Bottom
            ) {
                if (goleiro != null) {
                    StickerSlot(sticker = goleiro, onStickerClick = onStickerSelect, modifier = Modifier.weight(1f))
                }

                Column(modifier = Modifier.weight(2f)) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color(0xFF1E7A3E), RoundedCornerShape(4.dp))
                            .padding(vertical = 4.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = "TIME", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    }
                    Spacer(modifier = Modifier.height(6.dp))

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(1.5f)
                            .clip(RoundedCornerShape(8.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Image(
                            painter = painterResource(id = timeCompleto.imageRes),
                            contentDescription = "Time Rotacionado",
                            modifier = Modifier
                                .fillMaxSize()
                                .rotate(90f)
                                .scale(1.3f),
                            contentScale = ContentScale.Fit
                        )
                    }
                }
            }

            val rows = demaisJogadores.chunked(3)
            rows.forEach { rowPlayers ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    rowPlayers.forEach { player ->
                        StickerSlot(
                            sticker = player,
                            onStickerClick = onStickerSelect,
                            modifier = Modifier.weight(1f)
                        )
                    }
                    if (rowPlayers.size < 3) {
                        repeat(3 - rowPlayers.size) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            }
        }
    }
}