package com.pdm.grupo2.albumfigurinhas.data.models

data class Player(
    override val id: String,
    override val name: String,
    override val positionTag: String,
    override val imageRes: Int,
    override val isOwned: Boolean = true,
    override val isGlitter: Boolean = false,
    val isStarPlayer: Boolean = false,
    val badgeRes: Int? = null,
    val age: Int,
    val goals: Int,
    val assists: Int,
    val currentClub: String
) : Sticker