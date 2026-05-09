package com.example.starwarsbuscador.data.repository

import com.example.starwarsbuscador.data.model.Character
import com.example.starwarsbuscador.data.network.RetrofitInstance

class CharacterRepository {
    suspend fun getCharacters(page: Int = 1): Result<List<Character>> {
        return try {
            val response = RetrofitInstance.api.getCharacters(page)
            if (response.results.isNotEmpty()) {
                Result.success(response.results)
            } else {
                Result.failure(Exception("No hay personajes"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}