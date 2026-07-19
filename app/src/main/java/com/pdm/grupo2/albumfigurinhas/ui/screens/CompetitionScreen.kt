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
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.pdm.grupo2.albumfigurinhas.R
import com.pdm.grupo2.albumfigurinhas.data.models.CountryItem
import com.pdm.grupo2.albumfigurinhas.data.models.WorldCupCuriosity
import com.pdm.grupo2.albumfigurinhas.ui.states.CompetitionUiState
import com.pdm.grupo2.albumfigurinhas.ui.viewmodels.CompetitionViewModel

@SuppressLint("ConfigurationScreenWidthHeight")
@Composable
fun CompetitionScreen(
    onTeamSelect: (String) -> Unit,
    onTrophyClick: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: CompetitionViewModel = hiltViewModel()
) {
    LaunchedEffect(Unit) {
        viewModel.loadCuriosities()
    }

    val uiState by viewModel.uiState.collectAsState()

    val curiosities = (uiState as? CompetitionUiState.Success)?.curiosities ?: emptyList()

    var showCuriosityDialog by remember { mutableStateOf(false) }
    var currentCuriosity by remember { mutableStateOf<WorldCupCuriosity?>(null) }

    val countries = remember {
        listOf(
            CountryItem("brasil", "Brasil", R.drawable.flag_brasil),
            CountryItem("argentina", "Argentina", R.drawable.flag_argentina),
            CountryItem("franca", "França", R.drawable.flag_franca),
            CountryItem("espanha", "Espanha", R.drawable.flag_espanha),
            CountryItem("portugal", "Portugal", R.drawable.flag_portugal),
            CountryItem("holanda", "Holanda", R.drawable.flag_holanda),
            CountryItem("mexico", "México", R.drawable.flag_mexico),
            CountryItem("colombia", "Colômbia", R.drawable.flag_colombia),
            CountryItem("equador", "Equador", R.drawable.flag_equador)
        )
    }

    val scrollState = rememberScrollState()

    val configuration = LocalConfiguration.current
    val isTablet = configuration.screenWidthDp >= 600

    val titleFontSize = (if (isTablet) 54.sp else 40.sp)
    val subtitleFontSize = (if (isTablet) 46.sp else 34.sp)

    val tacaHeight = if (isTablet) 500.dp else 350.dp
    val cardHeight = if (isTablet) 170.dp else 80.dp

    val verticalBackgroundGap = if (isTablet) 280.dp else 120.dp

    Box(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
    ) {
        Image(
            painter = painterResource(id = R.drawable.bkg_inicial),
            contentDescription = null,
            modifier = Modifier.matchParentSize(),
            contentScale = ContentScale.Crop
        )

        Image(
            painter = painterResource(id = R.drawable.bkg_inicial),
            contentDescription = "Fundo Abstrato Copa 2026",
            modifier = Modifier
                .matchParentSize()
                .graphicsLayer(
                    translationY = -with(LocalDensity.current) { verticalBackgroundGap.toPx() }
                ),
            contentScale = ContentScale.Crop
        )

        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.Black.copy(alpha = 0.8f))
                    .padding(
                        top = if (isTablet) 80.dp else 56.dp,
                        bottom = if (isTablet) 48.dp else 32.dp
                    ),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "COPA DO MUNDO",
                    color = Color.White,
                    fontSize = titleFontSize,
                    fontWeight = FontWeight.Black,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "FIFA 2026",
                    color = Color.White,
                    fontSize = subtitleFontSize,
                    fontWeight = FontWeight.Black,
                    textAlign = TextAlign.Center
                )
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        top = if (isTablet) 24.dp else 16.dp,
                        end = if (isTablet) 40.dp else 24.dp
                    ),
                contentAlignment = Alignment.CenterEnd
            ) {
                Box(
                    modifier = Modifier
                        .size(if (isTablet) 80.dp else 56.dp)
                        .clip(RoundedCornerShape(50))
                        .background(Color.Black.copy(alpha = 0.8f))
                        .clickable(enabled = curiosities.isNotEmpty()) {
                            currentCuriosity = curiosities.random()
                            showCuriosityDialog = true
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_lampada),
                        contentDescription = "Curiosidades da Copa",
                        tint = if (curiosities.isNotEmpty()) Color(0xFFFFFFFF) else Color.Gray,
                        modifier = Modifier.size(if (isTablet) 40.dp else 26.dp)
                    )
                }
            }

            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ic_taca_copa),
                    contentDescription = "Taça da FIFA",
                    modifier = Modifier
                        .fillMaxWidth(if (isTablet) 0.75f else 0.65f)
                        .height(tacaHeight)
                        .offset(y = if (isTablet) (-15).dp else 8.dp)
                        .clickable { onTrophyClick() },
                    contentScale = ContentScale.Fit
                )
            }

            Spacer(modifier = Modifier.height(160.dp))

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.Black.copy(alpha = 0.8f))
                    .padding(
                        top = if (isTablet) 40.dp else 16.dp,
                        bottom = if (isTablet) 80.dp else 40.dp
                    ),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "SELEÇÕES",
                    color = Color.White,
                    fontSize = if (isTablet) 36.sp else 22.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = if (isTablet) 24.dp else 12.dp)
                )

                val chunks = countries.chunked(3)

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = if (isTablet) 40.dp else 16.dp),
                    verticalArrangement = Arrangement.spacedBy(if (isTablet) 28.dp else 16.dp)
                ) {
                    chunks.forEach { rowCountries ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(if (isTablet) 24.dp else 16.dp)
                        ) {
                            rowCountries.forEach { country ->
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(cardHeight)
                                        .clip(RoundedCornerShape(if (isTablet) 18.dp else 12.dp))
                                        .background(Color.White.copy(alpha = 0.15f))
                                        .clickable { onTeamSelect(country.id) }
                                        .padding(if (isTablet) 12.dp else 6.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Image(
                                        painter = painterResource(id = country.flagRes),
                                        contentDescription = country.name,
                                        modifier = Modifier
                                            .fillMaxSize()
                                            .clip(RoundedCornerShape(8.dp)),
                                        contentScale = ContentScale.Fit
                                    )
                                }
                            }

                            if (rowCountries.size < 3) {
                                repeat(3 - rowCountries.size) {
                                    Spacer(modifier = Modifier.weight(1f))
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    if (showCuriosityDialog && currentCuriosity != null) {
        AlertDialog(
            onDismissRequest = { showCuriosityDialog = false },
            confirmButton = {
                TextButton(
                    onClick = { showCuriosityDialog = false },
                    modifier = Modifier.padding(bottom = 4.dp, end = 8.dp)
                ) {
                    Text(
                        text = "Entendi",
                        color = Color(0xFF1E7A3E),
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    )
                }
            },
            title = {
                Text(
                    text = currentCuriosity!!.title,
                    fontWeight = FontWeight.Black,
                    fontSize = 22.sp,
                    color = Color.White
                )
            },
            text = {
                Text(
                    text = currentCuriosity!!.description,
                    fontSize = 15.sp,
                    color = Color.White.copy(alpha = 0.9f),
                    lineHeight = 22.sp
                )
            },
            containerColor = Color.Black.copy(alpha = 0.8f),
            tonalElevation = 0.dp,
            shape = RoundedCornerShape(24.dp)
        )
    }
}