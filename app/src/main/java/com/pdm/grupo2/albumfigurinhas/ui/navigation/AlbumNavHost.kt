package com.pdm.grupo2.albumfigurinhas.ui.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.pdm.grupo2.albumfigurinhas.ui.screens.CompetitionScreen
import com.pdm.grupo2.albumfigurinhas.ui.screens.MemoryGameScreen
import com.pdm.grupo2.albumfigurinhas.ui.screens.StickerDetailScreen
import com.pdm.grupo2.albumfigurinhas.ui.screens.TeamHistoryScreen
import com.pdm.grupo2.albumfigurinhas.ui.screens.TeamScreen
import com.pdm.grupo2.albumfigurinhas.ui.screens.WaitScreen

@Composable
fun AlbumNavHost(
    navController: NavHostController = rememberNavController()
) {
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
                        navController.navigate(TeamHistoryRoute(route.countryId))
                    } else {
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
                modifier = Modifier.fillMaxSize()
            )
        }

        composable<StickerDetailRoute> { backStackEntry ->
            val route = backStackEntry.toRoute<StickerDetailRoute>()

            StickerDetailScreen(
                countryId = route.countryId,
                stickerId = route.stickerId,
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}