package com.example.rickandmorty.ui.locationdetail

import com.example.rickandmorty.Location

data class LocationDetailState(
    val isLoading: Boolean = true,
    val data: Location? = null,
    val hasError: Boolean = false
)