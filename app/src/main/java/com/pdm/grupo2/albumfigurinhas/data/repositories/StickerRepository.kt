package com.pdm.grupo2.albumfigurinhas.data.repositories

import android.content.Context
import com.google.firebase.firestore.FirebaseFirestore
import com.pdm.grupo2.albumfigurinhas.data.models.*
import kotlinx.coroutines.tasks.await

class StickerRepository(private val context: Context) {

    private val firestore = FirebaseFirestore.getInstance()

    suspend fun getPlayerSticker(stickerId: String): Player? {
        return try {
            val document = firestore.collection("stickers")
                .document(stickerId)
                .get()
                .await()

            val firebasePlayer = document.toObject(PlayerFirebase::class.java)

            firebasePlayer?.toPlayer(context)
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    suspend fun getTeamHistory(acronym: String): TeamHistory? {
        return try {
            val document = firestore.collection("countries")
                .document(acronym.lowercase())
                .get()
                .await()

            val firebaseHistory = document.toObject(TeamHistoryFirebase::class.java)
            firebaseHistory?.toTeamHistory(context)
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }
}