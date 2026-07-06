package com.pdm.grupo2.albumfigurinhas.data.models

import android.content.Context
import com.pdm.grupo2.albumfigurinhas.utils.getDrawableId


data class PlayerFirebase(
    val id: String = "",
    val name: String = "",
    val positionTag: String = "",
    val imageStr: String = "",
    val isOwned: Boolean = false,
    val isGlitter: Boolean = false,
    val isStarPlayer: Boolean = false,
    val badgeStr: String? = null,
    val age: Int = 0,
    val goals: Int = 0,
    val assists: Int = 0,
    val currentClub: String = ""
) {
    fun toPlayer(context: Context): Player {
        return Player(
            id = id,
            name = name,
            positionTag = positionTag,
            imageRes = context.getDrawableId(imageStr),
            isOwned = isOwned,
            isGlitter = isGlitter,
            isStarPlayer = isStarPlayer,
            badgeRes = if (badgeStr != null) context.getDrawableId(badgeStr) else null,
            age = age,
            goals = goals,
            assists = assists,
            currentClub = currentClub
        )
    }
}