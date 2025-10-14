package com.example.rickandmorty.ui.locationdetail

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
import com.example.rickandmorty.Location
import com.example.rickandmorty.LocationDb
import com.example.rickandmorty.data.local.RickAndMortyDatabase
import com.example.rickandmorty.data.repository.LocationRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.serialization.Serializable

@Serializable
data class LocationDetail(val locationId: Int)

class LocationDetailViewModel(
    savedStateHandle: SavedStateHandle,
    private val locationRepository: LocationRepository
) : ViewModel() {

    private val _state = MutableStateFlow(LocationDetailState())
    val state = _state.asStateFlow()

    private val locationId: Int = savedStateHandle.toRoute<LocationDetail>().locationId

    init { loadLocation() }

    private fun loadLocation() {
        viewModelScope.launch {
            val location: Location? = locationRepository.getLocationById(locationId)
            _state.update { it.copy(location = location) }
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[APPLICATION_KEY] as Application)
                val database = RickAndMortyDatabase.getDatabase(application)
                val savedStateHandle = createSavedStateHandle()

                LocationDetailViewModel(
                    savedStateHandle = savedStateHandle,
                    locationRepository = LocationRepository(
                        database.locationDao(),
                        LocationDb()
                    )
                )
            }
        }
    }
}
