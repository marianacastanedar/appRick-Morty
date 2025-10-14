package com.example.rickandmorty.ui.characterdetail

import android.app.Application
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.navigation.toRoute
import com.example.rickandmorty.Character
import com.example.rickandmorty.CharacterDb
import com.example.rickandmorty.data.local.RickAndMortyDatabase
import com.example.rickandmorty.data.repository.CharacterRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CharacterDetailViewModel(
    savedStateHandle: SavedStateHandle,
    private val characterRepository: CharacterRepository
) : ViewModel() {

    private val _state = MutableStateFlow(CharacterDetailState())
    val state = _state.asStateFlow()

    private val characterId: Int = savedStateHandle.toRoute<CharacterDetail>().characterId

    init { loadCharacter() }

    private fun loadCharacter() {
        viewModelScope.launch {
            val character: Character? = characterRepository.getCharacterById(characterId)
            _state.update { it.copy(character = character) }
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[APPLICATION_KEY] as Application)
                val database = RickAndMortyDatabase.getDatabase(application)
                val savedStateHandle = createSavedStateHandle()

                CharacterDetailViewModel(
                    savedStateHandle = savedStateHandle,
                    characterRepository = CharacterRepository(
                        database.characterDao(),
                        CharacterDb()
                    )
                )
            }
        }
    }
}
