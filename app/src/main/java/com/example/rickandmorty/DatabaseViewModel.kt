package com.example.rickandmorty

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.rickandmorty.data.local.RickAndMortyDatabase
import com.example.rickandmorty.data.local.entity.CharacterEntity
import com.example.rickandmorty.data.local.entity.LocationEntity
import kotlinx.coroutines.launch



// Mariana Castañeda - 24481

class DatabaseViewModel(application: Application) : AndroidViewModel(application) {
    private val database = RickAndMortyDatabase.getDatabase(application)
    private val characterDao = database.characterDao()
    private val locationDao = database.locationDao()

    private val characterDb = CharacterDb()
    private val locationDb = LocationDb()

    fun populateCharacters() {
        viewModelScope.launch {
            try {
                val characters = characterDb.getAllCharacters()
                val characterEntities = characters.map { character ->
                    CharacterEntity(
                        id = character.id,
                        name = character.name,
                        status = character.status,
                        species = character.species,
                        gender = character.gender,
                        image = character.image
                    )
                }

                characterDao.insertAllCharacters(characterEntities)
                println("Excelente! ${characterEntities.size} personajes en Room")
            } catch (e: Exception) {
                println("Error al insertar personajes: ${e.message}")
            }
        }
    }

    fun populateLocations() {
        viewModelScope.launch {
            try {
                val locations = locationDb.getAllLocations()
                val locationEntities = locations.map { location ->
                    LocationEntity(
                        id = location.id,
                        name = location.name,
                        type = location.type,
                        dimension = location.dimension
                    )
                }

                locationDao.insertAllLocations(locationEntities)
                println("Bien! ${locationEntities.size} ubicaciones en Room")
            } catch (e: Exception) {
                println("Error al insertar las ubicaciones: ${e.message}")
            }
        }
    }

    fun populateAllData() {
        populateCharacters()
        populateLocations()
    }
}