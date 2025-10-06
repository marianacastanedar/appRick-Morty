package com.example.rickandmorty.ui.characterdetail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.example.rickandmorty.CharacterDb
import com.example.rickandmorty.navigation.CharacterDetail
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CharacterDetailViewModel(
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _state = MutableStateFlow(CharacterDetailState())
    val state = _state.asStateFlow()

    private val characterDb = CharacterDb()
    private val characterId: Int = savedStateHandle.toRoute<CharacterDetail>().characterId

    init {
        loadCharacter()
    }

    fun loadCharacter() {
        _state.update {
            it.copy(
                isLoading = true,
                hasError = false
            )
        }

        viewModelScope.launch {
            delay(2000L)
            val randomNumber = (1..10).random()

            if (randomNumber % 2 == 0) {
                _state.update {
                    it.copy(
                        isLoading = false,
                        data = characterDb.getCharacterById(characterId),
                        hasError = false
                    )
                }
            } else {
                _state.update {
                    it.copy(
                        isLoading = false,
                        data = null,
                        hasError = true
                    )
                }
            }
        }
    }
}