package com.pdm.grupo2.albumfigurinhas.ui.navigation

import kotlinx.serialization.Serializable

@Serializable
object WaitRoute

@Serializable
object CompetitionRoute

@Serializable
object MemoryGameRoute

@Serializable
data class TeamRoute(val countryId: String)

@Serializable
data class TeamHistoryRoute(val countryId: String)

@Serializable
data class StickerDetailRoute(val countryId: String, val stickerId: String)