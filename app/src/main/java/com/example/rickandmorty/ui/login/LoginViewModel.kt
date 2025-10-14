package com.example.rickandmorty.ui.login

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.rickandmorty.CharacterDb
import com.example.rickandmorty.LocationDb
import com.example.rickandmorty.data.datastore.UserPreferences
import com.example.rickandmorty.data.local.RickAndMortyDatabase
import com.example.rickandmorty.data.repository.AuthRepository
import com.example.rickandmorty.data.repository.CharacterRepository
import com.example.rickandmorty.data.repository.LocationRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class LoginState(
    val isLoading: Boolean = false
)

class LoginViewModel(
    private val authRepository: AuthRepository,
    private val characterRepository: CharacterRepository,
    private val locationRepository: LocationRepository
) : ViewModel() {

    private val _state = MutableStateFlow(LoginState())
    val state = _state.asStateFlow()

    fun login(name: String, onSuccess: () -> Unit) {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }

            try {
                authRepository.saveUserName(name)
                delay(4000L)
                characterRepository.syncCharacters()
                locationRepository.syncLocations()

                _state.update { it.copy(isLoading = false) }
                onSuccess()
            } catch (e: Exception) {
                _state.update { it.copy(isLoading = false) }
            }
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[APPLICATION_KEY] as Application)
                val database = RickAndMortyDatabase.getDatabase(application)
                val userPreferences = UserPreferences(application)

                LoginViewModel(
                    authRepository = AuthRepository(userPreferences),
                    characterRepository = CharacterRepository(
                        database.characterDao(),
                        CharacterDb()
                    ),
                    locationRepository = LocationRepository(
                        database.locationDao(),
                        LocationDb()
                    )
                )
            }
        }
    }
}