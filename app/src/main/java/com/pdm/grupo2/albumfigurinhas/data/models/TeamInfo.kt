package com.pdm.grupo2.albumfigurinhas.data.models

data class TeamInfo(
    override val id: String,
    override val name: String,
    override val positionTag: String,
    override val imageUrl: String,
    override val isStarPlayer: Boolean = false,
    override val badgeRes: Int? = null,
    override val camisa: String = "N/A",
    override val funcao: String = "Coletivo",
    override val destaqueText: String? = null,
    val isHorizontal: Boolean = false
) : Sticker