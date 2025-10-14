package com.example.rickandmorty.ui.characters

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.rickandmorty.Character
import com.example.rickandmorty.CharacterDb
import com.example.rickandmorty.data.local.RickAndMortyDatabase
import com.example.rickandmorty.data.repository.CharacterRepository
import kotlinx.coroutines.flow.Flow

class CharactersViewModel(
    private val characterRepository: CharacterRepository
) : ViewModel() {

    val characters: Flow<List<Character>> = characterRepository.getAllCharacters()

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[APPLICATION_KEY] as Application)
                val database = RickAndMortyDatabase.getDatabase(application)

                CharactersViewModel(
                    characterRepository = CharacterRepository(
                        database.characterDao(),
                        CharacterDb()
                    )
                )
            }
        }
    }
}