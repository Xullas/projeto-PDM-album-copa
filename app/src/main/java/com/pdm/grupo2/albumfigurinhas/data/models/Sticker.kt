package com.pdm.grupo2.albumfigurinhas.data.models

sealed interface Sticker {
    val id: String
    val name: String
    val positionTag: String
    val imageRes: Int
    val isOwned: Boolean
    val isGlitter: Boolean
}