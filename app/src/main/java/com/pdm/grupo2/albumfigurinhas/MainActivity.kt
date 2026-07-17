package com.pdm.grupo2.albumfigurinhas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreSettings
import com.google.firebase.firestore.PersistentCacheSettings
import com.pdm.grupo2.albumfigurinhas.ui.navigation.CompetitionRoute
import com.pdm.grupo2.albumfigurinhas.ui.navigation.MemoryGameRoute
import com.pdm.grupo2.albumfigurinhas.ui.navigation.StickerDetailRoute
import com.pdm.grupo2.albumfigurinhas.ui.navigation.TeamHistoryRoute
import com.pdm.grupo2.albumfigurinhas.ui.navigation.TeamRoute
import com.pdm.grupo2.albumfigurinhas.ui.navigation.WaitRoute
import com.pdm.grupo2.albumfigurinhas.ui.screens.CompetitionScreen
import com.pdm.grupo2.albumfigurinhas.ui.screens.MemoryGameScreen
import com.pdm.grupo2.albumfigurinhas.ui.screens.StickerDetailScreen
import com.pdm.grupo2.albumfigurinhas.ui.screens.TeamHistoryScreen
import com.pdm.grupo2.albumfigurinhas.ui.screens.TeamScreen
import com.pdm.grupo2.albumfigurinhas.ui.screens.WaitScreen
import com.pdm.grupo2.albumfigurinhas.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val db = FirebaseFirestore.getInstance()
        val settings = FirebaseFirestoreSettings.Builder()
            .setLocalCacheSettings(PersistentCacheSettings.newBuilder().build())
            .build()
        db.firestoreSettings = settings

        setContent {
            MyApplicationTheme {
                val navController = rememberNavController()

                NavHost(
                    navController = navController,
                    startDestination = WaitRoute
                ) {
                    composable<WaitRoute> {
                        WaitScreen(
                            onLoadingComplete = {
                                navController.navigate(CompetitionRoute) {
                                    popUpTo(WaitRoute) { inclusive = true }
                                }
                            }
                        )
                    }

                    composable<CompetitionRoute> {
                        CompetitionScreen(
                            onTeamSelect = { countryId ->
                                navController.navigate(TeamRoute(countryId))
                            },
                            onTrophyClick = {
                                navController.navigate(MemoryGameRoute)
                            },
                            modifier = Modifier.fillMaxSize()
                        )
                    }

                    composable<MemoryGameRoute> {
                        MemoryGameScreen(
                            onBackClick = {
                                navController.popBackStack()
                            },
                            modifier = Modifier.fillMaxSize()
                        )
                    }

                    composable<TeamRoute> { backStackEntry ->
                        val route = backStackEntry.toRoute<TeamRoute>()
                        LaunchedEffect(route.countryId) {
                        }

                        TeamScreen(
                            countryId = route.countryId,
                            onStickerSelect = { sticker ->
                                val isHistoryComponent = sticker::class.simpleName == "TeamInfo" ||
                                        sticker.positionTag.lowercase().contains("escudo") ||
                                        sticker.positionTag.lowercase().contains("time")

                                if (isHistoryComponent) {
                                    android.util.Log.d("ALBUM_NAVEGACAO", "👉 Navegando para História de: ${route.countryId}")
                                    navController.navigate(TeamHistoryRoute(route.countryId))
                                } else {
                                    android.util.Log.d("ALBUM_NAVEGACAO", "👉 Navegando para Detalhes do Sticker: ${sticker.id} (${sticker.name})")
                                    navController.navigate(
                                        StickerDetailRoute(
                                            countryId = route.countryId,
                                            stickerId = sticker.id
                                        )
                                    )
                                }
                            },
                            modifier = Modifier.fillMaxSize()
                        )
                    }

                    composable<TeamHistoryRoute> { backStackEntry ->
                        val route = backStackEntry.toRoute<TeamHistoryRoute>()

                        LaunchedEffect(route.countryId) {
                        }

                        TeamHistoryScreen(
                            countryId = route.countryId,
                            onBackClick = {
                                android.util.Log.d("ALBUM_NAVEGACAO", "👈 Voltando da História")
                                navController.popBackStack()
                            },
                            modifier = Modifier.fillMaxSize()
                        )
                    }

                    composable<StickerDetailRoute> { backStackEntry ->
                        val route = backStackEntry.toRoute<StickerDetailRoute>()

                        androidx.compose.runtime.LaunchedEffect(route.stickerId) {
                            android.util.Log.d("ALBUM_NAVEGACAO", "🔍 Entrou na StickerDetailRoute | País: ${route.countryId} | Sticker: ${route.stickerId}")
                        }

                        StickerDetailScreen(
                            countryId = route.countryId,
                            stickerId = route.stickerId,
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                }
            }
        }
    }
}