package com.pdm.grupo2.albumfigurinhas.data.repositories

import android.content.Context
import android.util.Log
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FirebaseFirestore
import com.pdm.grupo2.albumfigurinhas.R
import com.pdm.grupo2.albumfigurinhas.data.models.Coach
import com.pdm.grupo2.albumfigurinhas.data.models.CountryData
import com.pdm.grupo2.albumfigurinhas.data.models.Player
import com.pdm.grupo2.albumfigurinhas.data.models.Sticker
import com.pdm.grupo2.albumfigurinhas.data.models.TeamInfo
import com.pdm.grupo2.albumfigurinhas.data.models.WorldCupCuriosity
import com.pdm.grupo2.albumfigurinhas.utils.getDrawableId
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class StickerRepository @Inject constructor(
    private val context: Context,
    private val firestore: FirebaseFirestore
) {

    private fun mapDocumentToSticker(document: DocumentSnapshot): Sticker? {
        if (!document.exists()) return null

        val positionTag = document.getString("positionTag")?.uppercase() ?: ""
        val id = document.getString("id") ?: ""
        val name = document.getString("name") ?: ""
        val imageStr = document.getString("imageStr") ?: ""
        val badgeStr = document.getString("badgeStr")
        val badgeRes = if (badgeStr != null) context.getDrawableId(badgeStr) else null
        val camisa = document.getString("camisa") ?: "N/A"
        val funcao = document.getString("funcao") ?: "Jogador"
        val destaqueText = document.getString("destaqueText")
        val isStarPlayer = document.getBoolean("isStarPlayer") == true || badgeStr != null
        val ageNum = document.get("age") as? Number
        val goalsNum = document.get("goals") as? Number
        val assistsNum = document.get("assists") as? Number
        val worldCupsWonNum = document.get("worldCupsWon") as? Number

        return when (positionTag) {
            "TÉCNICO" -> {
                Coach(
                    id = id,
                    name = name,
                    positionTag = "TÉCNICO",
                    imageUrl = imageStr,
                    isStarPlayer = isStarPlayer,
                    badgeRes = badgeRes ?: R.drawable.ic_badge_tecnico,
                    nationality = document.getString("nationality") ?: "",
                    worldCupsWon = worldCupsWonNum?.toInt() ?: 0,
                    tacticalSchema = document.getString("tacticalSchema") ?: "4-3-3",
                    camisa = camisa,
                    funcao = funcao,
                    destaqueText = destaqueText
                )
            }
            "ESCUDO", "TIME" -> {
                TeamInfo(
                    id = id,
                    name = name,
                    positionTag = positionTag,
                    imageUrl = imageStr,
                    isStarPlayer = false,
                    badgeRes = null,
                    camisa = camisa,
                    funcao = funcao,
                    destaqueText = destaqueText,
                    isHorizontal = document.getBoolean("isHorizontal") == true
                )
            }
            else -> {
                Player(
                    id = id,
                    name = name,
                    positionTag = positionTag,
                    imageUrl = imageStr,
                    isStarPlayer = isStarPlayer,
                    badgeRes = badgeRes,
                    age = ageNum?.toInt() ?: 0,
                    goals = goalsNum?.toInt() ?: 0,
                    assists = assistsNum?.toInt() ?: 0,
                    currentClub = document.getString("currentClub") ?: "",
                    camisa = camisa,
                    funcao = funcao,
                    destaqueText = destaqueText
                )
            }
        }
    }

    suspend fun getPlayerSticker(countryId: String, stickerId: String): Sticker? {
        return try {
            val document = firestore.collection("countries")
                .document(countryId.lowercase())
                .collection("stickers")
                .document(stickerId)
                .get()
                .await()

            mapDocumentToSticker(document)
        } catch (e: Exception) {
            Log.e("REPOSITORIO", "Erro ao buscar figurinha: $stickerId", e)
            null
        }
    }

    suspend fun getTeamStickers(countryId: String): List<Sticker> {
        return try {
            val querySnapshot = firestore.collection("countries")
                .document(countryId.lowercase())
                .collection("stickers")
                .get()
                .await()

            parseAndSortStickers(querySnapshot.documents)
        } catch (e: Exception) {
            Log.e("REPOSITORIO", "Erro ao carregar o elenco", e)
            emptyList()
        }
    }

    suspend fun getMultipleTeamsStickers(countryIds: List<String>): List<Pair<String, List<Sticker>>> {
        val results = mutableListOf<Pair<String, List<Sticker>>>()
        for (countryId in countryIds) {
            try {
                val querySnapshot = firestore.collection("countries")
                    .document(countryId.lowercase())
                    .collection("stickers")
                    .get()
                    .await()

                val stickersList = querySnapshot.documents.mapNotNull { doc ->
                    mapDocumentToSticker(doc)
                }.sortedBy { it.id }

                results.add(countryId to stickersList)
            } catch (e: Exception) {
                Log.e("REPOSITORIO", "Erro ao carregar time para o jogo: $countryId", e)
            }
        }
        return results
    }

    suspend fun getCountryData(countryId: String): CountryData? {
        return try {
            val document = firestore.collection("countries")
                .document(countryId.lowercase())
                .get()
                .await()

            parseCountryData(document, countryId)
        } catch (e: Exception) {
            Log.e("REPOSITORIO", "Erro ao buscar metadados do país: $countryId", e)
            null
        }
    }

    suspend fun getAllCuriosities(): List<WorldCupCuriosity> {
        return try {
            val querySnapshot = firestore.collection("curiosities")
                .get()
                .await()

            querySnapshot.documents.mapNotNull { doc ->
                doc.toObject(WorldCupCuriosity::class.java)
            }
        } catch (e: Exception) {
            Log.e("StickerRepository", "Erro ao carregar curiosidades", e)
            emptyList()
        }
    }

    private fun parseAndSortStickers(documents: List<DocumentSnapshot>): List<Sticker> {
        val stickersList = mutableListOf<Sticker>()
        for (document in documents) {
            val sticker = mapDocumentToSticker(document)
            if (sticker != null) {
                stickersList.add(sticker)
            }
        }
        return stickersList.sortedBy { it.id }.toList()
    }

    private fun parseCountryData(document: DocumentSnapshot, countryId: String): CountryData? {
        if (!document.exists()) return null
        return CountryData(
            id = document.getString("id") ?: countryId,
            countryName = document.getString("countryName") ?: "",
            acronym = document.getString("acronym") ?: "",
            titlesCount = document.getLong("titlesCount")?.toInt() ?: 0,
            bkgImageStr = document.getString("bkgImageStr") ?: "",
            primaryColor = document.getString("primaryColor") ?: "#111111",
            secondaryColor = document.getString("secondaryColor") ?: "#222222",
            area = document.getString("area") ?: "",
            capital = document.getString("capital") ?: "",
            continent = document.getString("continent") ?: "",
            curiosity = document.getString("curiosity") ?: "",
            currency = document.getString("currency") ?: "",
            flagStr = document.getString("flagStr") ?: "",
            gdp = document.getString("gdp") ?: "",
            officialLanguage = document.getString("officialLanguage") ?: "",
            population = document.getString("population") ?: "",
            historyText = document.getString("historyText") ?: ""
        )
    }
}