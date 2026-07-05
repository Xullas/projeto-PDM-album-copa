package com.pdm.grupo2.albumfigurinhas.data.models

data class Coach(
    override val id: String,
    override val name: String,
    override val positionTag: String = "TÉCNICO",
    override val imageRes: Int,
    override val isOwned: Boolean = true,
    override val isGlitter: Boolean = false,
    val isLegendary: Boolean = false,
    val badgeRes: Int? = null,
    val nationality: String,
    val worldCupsWon: Int,
    val tacticalSchema: String
) : Sticker