package com.pdm.grupo2.albumfigurinhas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.pdm.grupo2.albumfigurinhas.data.models.TeamHistory
import com.pdm.grupo2.albumfigurinhas.data.repositories.StickerRepository
import com.pdm.grupo2.albumfigurinhas.ui.navigation.CompetitionRoute
import com.pdm.grupo2.albumfigurinhas.ui.navigation.StickerDetailRoute
import com.pdm.grupo2.albumfigurinhas.ui.navigation.TeamHistoryRoute
import com.pdm.grupo2.albumfigurinhas.ui.navigation.TeamRoute
import com.pdm.grupo2.albumfigurinhas.ui.navigation.WaitRoute
import com.pdm.grupo2.albumfigurinhas.ui.screens.CompetitionScreen
import com.pdm.grupo2.albumfigurinhas.ui.screens.StickerDetailScreen
import com.pdm.grupo2.albumfigurinhas.ui.screens.TeamHistoryScreen
import com.pdm.grupo2.albumfigurinhas.ui.screens.TeamScreen
import com.pdm.grupo2.albumfigurinhas.ui.screens.WaitScreen
import com.pdm.grupo2.albumfigurinhas.ui.theme.MyApplicationTheme
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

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
                            modifier = Modifier.fillMaxSize()
                        )
                    }

                    composable<TeamRoute> { backStackEntry ->
                        val route = backStackEntry.toRoute<TeamRoute>()

                        TeamScreen(
                            onStickerSelect = { sticker ->
                                val isHistoryComponent = sticker::class.simpleName == "TeamInfo" ||
                                        sticker.positionTag.lowercase().contains("escudo") ||
                                        sticker.positionTag.lowercase().contains("time")

                                if (isHistoryComponent) {
                                    navController.navigate(TeamHistoryRoute(route.countryId))
                                } else {
                                    navController.navigate(StickerDetailRoute(sticker.id))
                                }
                            },
                            modifier = Modifier.fillMaxSize()
                        )
                    }

                    composable<TeamHistoryRoute> { backStackEntry ->
                        val route = backStackEntry.toRoute<TeamHistoryRoute>()
                        val context = LocalContext.current
                        val repository = remember { StickerRepository(context) }

                        val historyState = produceState<TeamHistory?>(initialValue = null) {
                            value = repository.getTeamHistory(route.countryId)
                        }

                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            val historyData = historyState.value
                            if (historyData != null) {
                                TeamHistoryScreen(
                                    history = historyData,
                                    onBackClick = { navController.popBackStack() },
                                    modifier = Modifier.fillMaxSize()
                                )
                            } else {
                                CircularProgressIndicator()
                            }
                        }
                    }

                    composable<StickerDetailRoute> { backStackEntry ->
                        val route = backStackEntry.toRoute<StickerDetailRoute>()
                        val context = LocalContext.current

                        val repository = remember { StickerRepository(context) }

                        val playerState = produceState<com.pdm.grupo2.albumfigurinhas.data.models.Player?>(initialValue = null) {
                            value = repository.getPlayerSticker(route.stickerId)
                        }

                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            val playerData = playerState.value
                            if (playerData != null) {
                                StickerDetailScreen(
                                    sticker = playerData,
                                    modifier = Modifier.fillMaxSize()
                                )
                            } else {
                                CircularProgressIndicator()
                            }
                        }
                    }
                }
            }
        }
    }
}