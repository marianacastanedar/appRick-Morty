package com.example.rickandmorty.data.repository

import com.example.rickandmorty.Location
import com.example.rickandmorty.LocationDb
import com.example.rickandmorty.data.local.dao.LocationDao
import com.example.rickandmorty.data.local.entity.LocationEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class LocationRepository(
    private val locationDao: LocationDao,
    private val locationDb: LocationDb
) {

    fun getAllLocations(): Flow<List<Location>> {
        return locationDao.getAllLocations().map { entities ->
            entities.map { entity ->
                Location(
                    id = entity.id,
                    name = entity.name,
                    type = entity.type,
                    dimension = entity.dimension
                )
            }
        }
    }

    suspend fun getLocationById(id: Int): Location? {
        return locationDao.getLocationById(id)?.let { entity ->
            Location(
                id = entity.id,
                name = entity.name,
                type = entity.type,
                dimension = entity.dimension
            )
        }
    }

    suspend fun syncLocations() {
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
    }
}