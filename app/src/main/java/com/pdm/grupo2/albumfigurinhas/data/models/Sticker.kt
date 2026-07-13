package com.pdm.grupo2.albumfigurinhas.data.models

sealed interface Sticker {
    val id: String
    val name: String
    val positionTag: String
    val imageUrl: String
    val isStarPlayer: Boolean
    val badgeRes: Int?
    val camisa: String
    val funcao: String
    val destaqueText: String?
}