package com.pdm.grupo2.albumfigurinhas.data.models

data class MemoryCard(
    val id: Int,
    val sticker: Sticker,
    var isFlipped: Boolean = false,
    var isMatched: Boolean = false
)