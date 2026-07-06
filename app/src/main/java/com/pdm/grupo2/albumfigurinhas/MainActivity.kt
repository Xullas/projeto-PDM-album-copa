package com.pdm.grupo2.albumfigurinhas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.pdm.grupo2.albumfigurinhas.data.models.TeamHistory
import com.pdm.grupo2.albumfigurinhas.ui.screens.CompetitionScreen
import com.pdm.grupo2.albumfigurinhas.ui.screens.TeamHistoryScreen
import com.pdm.grupo2.albumfigurinhas.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.Black),
                    contentAlignment = Alignment.Center
                ) {
                    Box(
                        modifier = Modifier
                            .size(width = 412.dp, height = 917.dp)
                            .background(Color.White),
                        contentAlignment = Alignment.Center
                    ) {
                        AppMainContent()
                    }
                }
            }
        }
    }
}

@Composable
fun AppMainContent() {
    CompetitionScreen(onTeamSelect = { countryId ->
        println("Seleção selecionada: $countryId")
    })
}

@Preview(showBackground = true, widthDp = 412, heightDp = 917)
@Composable
fun MainActivityPreview() {
    MyApplicationTheme {
        Box(
            modifier = Modifier
                .size(width = 412.dp, height = 917.dp)
                .background(Color.White),
            contentAlignment = Alignment.Center
        ) {

            val mockBrasilHistory = TeamHistory(
                acronym = "BRA",
                countryName = "Brasil",
                continent = "América do Sul",
                flagRes = R.drawable.flag_brasil,
                historyText = "O futebol chegou ao Brasil no final do século XIX, trazido por Charles Miller em 1894, que retornou da Inglaterra com bolas e um livro de regras debaixo do braço...",
                population = "215,3 milhões",
                area = "8.515.767 km²",
                capital = "Brasília",
                officialLanguage = "Português",
                currency = "Real",
                gdp = "2,08 bilhões",
                curiosity = "O Brasil é o maior país da América do Sul e o quinto maior do mundo, abrigando cerca de 60% da Floresta Amazônica."
            )

            TeamHistoryScreen(history = mockBrasilHistory)
        }
    }
}