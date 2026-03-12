package com.example.rickandmortyapp.presentation.list


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.rickandmortyapp.domain.model.Character
import com.example.rickandmortyapp.domain.usecase.GetCharactersUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed interface ListUiState {
    data object Loading : ListUiState
    data class Success(val characters: List<Character>) : ListUiState
    data class Error(val message: String) : ListUiState
}

@HiltViewModel
class CharacterListViewModel @Inject constructor(
    private val getCharacters: GetCharactersUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<ListUiState>(ListUiState.Loading)
    val uiState: StateFlow<ListUiState> = _uiState.asStateFlow()

    init {
        loadCharacters()
    }

    fun loadCharacters() {
        _uiState.update { ListUiState.Loading }
        viewModelScope.launch {
            getCharacters(page = 1)
                .onSuccess { characters ->
                    _uiState.update { ListUiState.Success(characters) }
                }
                .onFailure { error ->
                    _uiState.update {
                        ListUiState.Error(
                            error.message ?: "Unable to load characters. Check your connection."
                        )
                    }
                }
        }
    }
}