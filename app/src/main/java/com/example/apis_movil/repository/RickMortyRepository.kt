package com.example.apis_movil.repository

import com.example.apis_movil.model.CharacterResponse
import com.example.apis_movil.remote.RetrofitInstance

class RickMortyRepository {

    private val api = RetrofitInstance.rickMortyApi

    suspend fun getCharacters(): Result<CharacterResponse> {
        return try {
            Result.success(api.getCharacters())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
