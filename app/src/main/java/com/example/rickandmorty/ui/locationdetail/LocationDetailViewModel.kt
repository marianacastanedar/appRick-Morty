package com.example.rickandmorty.ui.locationdetail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.example.rickandmorty.LocationDb
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class LocationDetailViewModel(
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _state = MutableStateFlow(LocationDetailState())
    val state = _state.asStateFlow()

    private val locationDb = LocationDb()
    private val locationId: Int = savedStateHandle.toRoute<LocationDetail>().locationId

    init {
        loadLocation()
    }

    fun loadLocation() {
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
                        data = locationDb.getLocationById(locationId),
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