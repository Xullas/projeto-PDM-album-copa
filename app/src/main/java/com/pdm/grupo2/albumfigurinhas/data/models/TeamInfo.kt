package com.pdm.grupo2.albumfigurinhas.data.models

data class TeamInfo(
    override val id: String,
    override val name: String,
    override val positionTag: String,
    override val imageRes: Int,
    override val isOwned: Boolean = true,
    override val isGlitter: Boolean = true,
    val isHorizontal: Boolean = false,
    val acronym: String = "BRA",
    val titlesCount: Int = 5
) : Sticker