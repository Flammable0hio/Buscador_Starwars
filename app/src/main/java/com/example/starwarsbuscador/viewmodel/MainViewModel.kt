package com.example.starwarsbuscador.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.starwarsbuscador.data.model.Character
import com.example.starwarsbuscador.data.repository.CharacterRepository
import kotlinx.coroutines.launch

sealed class UiState {
    object Loading : UiState()
    data class Success(val characters: List<Character>) : UiState()
    data class Error(val message: String) : UiState()
}

class MainViewModel : ViewModel() {
    private val repository = CharacterRepository()

    private val _uiState = MutableLiveData<UiState>()
    val uiState: LiveData<UiState> = _uiState

    private var allCharacters = listOf<Character>()

    init {
        fetchCharacters()
    }

    fun fetchCharacters() {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            val result = repository.getCharacters()
            result.onSuccess { characters ->
                allCharacters = characters
                _uiState.value = UiState.Success(characters)
            }.onFailure { error ->
                _uiState.value = UiState.Error(error.message ?: "Error desconocido")
            }
        }
    }

    fun filterCharacters(query: String) {
        if (query.isEmpty()) {
            _uiState.value = UiState.Success(allCharacters)
        } else {
            val filtered = allCharacters.filter {
                it.name.contains(query, ignoreCase = true)
            }
            _uiState.value = UiState.Success(filtered)
        }
    }
}