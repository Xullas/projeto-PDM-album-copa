package com.pdm.grupo2.albumfigurinhas.data.models

data class Coach(
    override val id: String,
    override val name: String,
    override val positionTag: String = "TÉCNICO",
    override val imageUrl: String,
    override val isStarPlayer: Boolean = false,
    override val badgeRes: Int? = null,
    override val camisa: String = "N/A",
    override val funcao: String = "Treinador",
    override val destaqueText: String? = null,
    val nationality: String,
    val worldCupsWon: Int,
    val tacticalSchema: String
) : Sticker