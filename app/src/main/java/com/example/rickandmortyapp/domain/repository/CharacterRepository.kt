package com.example.rickandmortyapp.domain.repository

import com.example.rickandmortyapp.domain.model.Character

interface CharacterRepository{
    suspend fun getCharacters(page: Int): Result<List<com.example.rickandmortyapp.domain.model.Character>>
    suspend fun getCharacterById(id: Int): Result<Character>
}