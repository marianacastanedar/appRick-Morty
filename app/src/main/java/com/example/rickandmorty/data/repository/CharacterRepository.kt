package com.example.rickandmorty.data.repository

import com.example.rickandmorty.Character
import com.example.rickandmorty.CharacterDb
import com.example.rickandmorty.data.local.dao.CharacterDao
import com.example.rickandmorty.data.local.entity.CharacterEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class CharacterRepository(
    private val characterDao: CharacterDao,
    private val characterDb: CharacterDb
) {

    fun getAllCharacters(): Flow<List<Character>> {
        return characterDao.getAllCharacters().map { entities ->
            entities.map { entity ->
                Character(
                    id = entity.id,
                    name = entity.name,
                    status = entity.status,
                    species = entity.species,
                    gender = entity.gender,
                    image = entity.image
                )
            }
        }
    }

    suspend fun getCharacterById(id: Int): Character? {
        return characterDao.getCharacterById(id)?.let { entity ->
            Character(
                id = entity.id,
                name = entity.name,
                status = entity.status,
                species = entity.species,
                gender = entity.gender,
                image = entity.image
            )
        }
    }

    suspend fun syncCharacters() {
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
    }
}