package com.example.rickandmortyapp.presentation.detail


import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.rickandmortyapp.domain.model.Character
import com.example.rickandmortyapp.domain.usecase.GetCharacterDetailUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed interface DetailUiState {
    data object Loading : DetailUiState
    data class Success(val character: Character) : DetailUiState
    data class Error(val message: String) : DetailUiState
}

@HiltViewModel
class CharacterDetailViewModel @Inject constructor(
    private val getCharacterDetails: GetCharacterDetailUseCase,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val characterId: Int = checkNotNull(savedStateHandle["characterId"])

    private val _uiState = MutableStateFlow<DetailUiState>(DetailUiState.Loading)
    val uiState: StateFlow<DetailUiState> = _uiState.asStateFlow()

    init {
        loadCharacter()
    }

    fun loadCharacter() {
        _uiState.update { DetailUiState.Loading }
        viewModelScope.launch {
            getCharacterDetails(characterId)
                .onSuccess { character ->
                    _uiState.update { DetailUiState.Success(character) }
                }
                .onFailure { error ->
                    _uiState.update {
                        DetailUiState.Error(
                            error.message ?: "Unable to load character. Check your connection."
                        )
                    }
                }
        }
    }
}