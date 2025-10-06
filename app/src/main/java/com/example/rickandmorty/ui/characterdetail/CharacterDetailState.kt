package com.example.rickandmorty.ui.characterdetail

import com.example.rickandmorty.Character

data class CharacterDetailState(
    val isLoading: Boolean = true,
    val data: Character? = null,
    val hasError: Boolean = false
)