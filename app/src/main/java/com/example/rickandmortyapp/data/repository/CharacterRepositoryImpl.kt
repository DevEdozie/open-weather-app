package com.example.rickandmortyapp.data.repository

import com.example.rickandmortyapp.data.remote.RickMortyApi
import com.example.rickandmortyapp.data.remote.dto.CharacterDto
import com.example.rickandmortyapp.domain.model.Character
import com.example.rickandmortyapp.domain.repository.CharacterRepository
import javax.inject.Inject

class CharacterRepositoryImpl @Inject constructor(
    private val api: RickMortyApi
) : CharacterRepository {
    override suspend fun getCharacters(page: Int): Result<List<Character>> =
        runCatching {
            api.getCharacters(page).results.map { it.toDomain() }
        }


    override suspend fun getCharacterById(id: Int): Result<Character> =
        runCatching {
            api.getCharacterById(id).toDomain()
        }

    private fun CharacterDto.toDomain() = Character(
        id = id,
        name = name,
        status = status,
        species = species,
        gender = gender,
        originName = origin.name,
        locationName = location.name,
        imageUrl = image,
    )
}