package com.pdm.grupo2.albumfigurinhas.data.models

data class Player(
    override val id: String,
    override val name: String,
    override val positionTag: String,
    override val imageUrl: String,
    override val isStarPlayer: Boolean = false,
    override val badgeRes: Int? = null,
    override val camisa: String = "10",
    override val funcao: String = "Jogador",
    override val destaqueText: String? = null,
    val age: Int,
    val goals: Int,
    val assists: Int,
    val currentClub: String
) : Sticker