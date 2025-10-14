package com.example.rickandmorty.data.repository

import com.example.rickandmorty.data.datastore.UserPreferences
import kotlinx.coroutines.flow.Flow

class AuthRepository(private val userPreferences: UserPreferences) {

    val userName: Flow<String?> = userPreferences.userName

    suspend fun saveUserName(name: String) {
        userPreferences.saveUserName(name)
    }

    suspend fun logout() {
        userPreferences.clearUserName()
    }
}