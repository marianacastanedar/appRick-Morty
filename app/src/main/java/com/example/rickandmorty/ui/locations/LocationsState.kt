package com.example.rickandmorty.ui.locations

import com.example.rickandmorty.Location

data class LocationsState(
    val isLoading: Boolean = true,
    val data: List<Location> = emptyList(),
    val hasError: Boolean = false
)