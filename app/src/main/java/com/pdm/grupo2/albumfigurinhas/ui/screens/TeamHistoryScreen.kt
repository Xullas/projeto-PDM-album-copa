package com.pdm.grupo2.albumfigurinhas.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pdm.grupo2.albumfigurinhas.R
import com.pdm.grupo2.albumfigurinhas.data.models.TeamHistory

@Composable
fun TeamHistoryScreen(
    history: TeamHistory,
    modifier: Modifier = Modifier,
    onBackClick: () -> Unit
) {
    val scrollState = rememberScrollState()

    val backgroundColors = when (history.acronym) {
        "BRA" -> listOf(Color(0xFF009B3A), Color(0xFFFED100))
        "ARG" -> listOf(Color(0xFF74ACDF), Color(0xFFFFFFFF))
        else -> listOf(Color(0xFF111111), Color(0xFF222222))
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

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(modifier = Modifier.height(12.dp))
            Image(
                painter = painterResource(id = history.flagRes),
                contentDescription = "Bandeira",
                modifier = Modifier
                    .size(width = 120.dp, height = 80.dp)
                    .shadow(
                        elevation = 8.dp,
                        shape = RoundedCornerShape(8.dp),
                        ambientColor = Color.Black,
                        spotColor = Color.Black
                    )
                    .clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Crop
            )

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(text = history.acronym, fontSize = 28.sp, fontWeight = FontWeight.Black, color = Color.White)
                Text(text = history.countryName.uppercase(), fontSize = 36.sp, fontWeight = FontWeight.Black, color = Color.White)
                Text(text = history.continent, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.White.copy(alpha = 0.8f))
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF111111).copy(alpha = 0.85f), RoundedCornerShape(16.dp))
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(text = "História:", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color.White)
                Text(
                    text = history.historyText,
                    fontSize = 14.sp,
                    color = Color.White.copy(alpha = 0.9f),
                    lineHeight = 20.sp,
                    textAlign = TextAlign.Justify
                )
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF111111).copy(alpha = 0.85f), RoundedCornerShape(16.dp))
                    .padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_mapa_mundo),
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(75.dp)
                )
                Column {
                    Text(text = "Dados do país", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    Text(text = "Geografia, população e curiosidades", fontSize = 12.sp, color = Color.White.copy(alpha = 0.6f))
                }
            }

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                GridInfoBox(modifier = Modifier.weight(1f), label = "POPULAÇÃO", value = history.population, iconId = R.drawable.ic_populacao)
                GridInfoBox(modifier = Modifier.weight(1f), label = "ÁREA", value = history.area, iconId = R.drawable.ic_area)
            }
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                GridInfoBox(modifier = Modifier.weight(1f), label = "CONTINENTE", value = history.continent, iconId = R.drawable.ic_mapa_mundo)
                GridInfoBox(modifier = Modifier.weight(1f), label = "CAPITAL", value = history.capital, iconId = R.drawable.ic_capital)
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF111111).copy(alpha = 0.85f), RoundedCornerShape(12.dp))
                    .padding(8.dp)
            ) {
                TableRowInfo(label = "IDIOMA OFICIAL", value = history.officialLanguage)
                TableRowInfo(label = "MOEDA", value = history.currency)
                TableRowInfo(label = "PIB", value = history.gdp)
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF111111).copy(alpha = 0.85f), RoundedCornerShape(16.dp))
                    .border(1.dp, Color.White.copy(alpha = 0.1f), RoundedCornerShape(16.dp))
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(text = "CURIOSIDADE", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color.White.copy(alpha = 0.6f))
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_lampada),
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(80.dp)
                    )
                    Text(text = history.curiosity, fontSize = 13.sp, color = Color.White, lineHeight = 18.sp)
                }
            }
        }
    }
}


@Composable
fun GridInfoBox(modifier: Modifier = Modifier, label: String, value: String, iconId: Int) {
    Column(
        modifier = modifier
            .background(Color(0xFF111111).copy(alpha = 0.85f), RoundedCornerShape(16.dp))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Icon(painter = painterResource(id = iconId), contentDescription = null, tint = Color.White, modifier = Modifier.size(40.dp))
        Column {
            Text(text = label, fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Color.White.copy(alpha = 0.5f))
            Text(text = value, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.White)
        }
    }
}

@Composable
fun TableRowInfo(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 10.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = label, fontSize = 12.sp, color = Color.White.copy(alpha = 0.6f), fontWeight = FontWeight.Bold)
        Text(text = value, fontSize = 13.sp, color = Color.White, fontWeight = FontWeight.Bold)
    }
}