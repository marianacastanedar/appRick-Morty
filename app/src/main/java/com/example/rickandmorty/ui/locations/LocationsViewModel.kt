package com.example.rickandmorty.ui.locations

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.rickandmorty.Location
import com.example.rickandmorty.LocationDb
import com.example.rickandmorty.data.local.RickAndMortyDatabase
import com.example.rickandmorty.data.repository.LocationRepository
import kotlinx.coroutines.flow.Flow

class LocationsViewModel(
    private val locationRepository: LocationRepository
) : ViewModel() {

    val locations: Flow<List<Location>> = locationRepository.getAllLocations()

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[APPLICATION_KEY] as Application)
                val database = RickAndMortyDatabase.getDatabase(application)

                LocationsViewModel(
                    locationRepository = LocationRepository(
                        database.locationDao(),
                        LocationDb()
                    )
                )
            }
        }
    }
}