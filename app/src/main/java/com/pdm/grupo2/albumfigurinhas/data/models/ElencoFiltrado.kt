package com.pdm.grupo2.albumfigurinhas.data.models

data class ElencoFiltrado(
    val escudo: Sticker?,
    val tecnico: Coach?,
    val timeCompleto: TeamInfo?,
    val goleiro: Player?,
    val demaisJogadores: List<Player>
)