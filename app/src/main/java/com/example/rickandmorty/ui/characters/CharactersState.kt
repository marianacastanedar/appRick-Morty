package com.example.rickandmorty.ui.characters

import com.example.rickandmorty.Character

data class CharactersState(
    val isLoading: Boolean = true,
    val data: List<Character> = emptyList(),
    val hasError: Boolean = false
)
