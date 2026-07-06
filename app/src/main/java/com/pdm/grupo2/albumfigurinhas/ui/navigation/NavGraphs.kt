package com.pdm.grupo2.albumfigurinhas.ui.navigation

import kotlinx.serialization.Serializable

@Serializable
object WaitRoute

@Serializable
object CompetitionRoute

@Serializable
data class TeamRoute(val countryId: String)

@Serializable
data class TeamHistoryRoute(val countryId: String)

@Serializable
data class StickerDetailRoute(val stickerId: String)