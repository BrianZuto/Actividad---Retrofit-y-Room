package com.example.retrofityroom.ui.screens.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.retrofityroom.domain.model.PokemonDetail
import com.example.retrofityroom.domain.repository.PokemonRepository
import com.example.retrofityroom.util.ConnectivityObserver
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed interface PokemonDetailUiState {
    data object Loading : PokemonDetailUiState
    data class Success(val pokemon: PokemonDetail, val fromCache: Boolean = false) : PokemonDetailUiState
    data class Error(val message: String) : PokemonDetailUiState
}

@HiltViewModel
class PokemonDetailViewModel @Inject constructor(
    private val repository: PokemonRepository,
    private val connectivityObserver: ConnectivityObserver,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val pokemonId: Int = checkNotNull(savedStateHandle["pokemonId"])

    private val _uiState = MutableStateFlow<PokemonDetailUiState>(PokemonDetailUiState.Loading)
    val uiState: StateFlow<PokemonDetailUiState> = _uiState.asStateFlow()

    init { loadDetail() }

    fun retry() = loadDetail()

    private fun loadDetail() {
        viewModelScope.launch {
            _uiState.value = PokemonDetailUiState.Loading
            if (connectivityObserver.isCurrentlyOnline()) {
                try {
                    val detail = repository.getPokemonDetail(pokemonId)
                    _uiState.value = PokemonDetailUiState.Success(detail)
                } catch (e: Exception) {
                    val cached = repository.getPokemonDetailFromRoom(pokemonId)
                    _uiState.value = if (cached != null) {
                        PokemonDetailUiState.Success(cached, fromCache = true)
                    } else {
                        PokemonDetailUiState.Error(e.message ?: "Error al cargar datos")
                    }
                }
            } else {
                val cached = repository.getPokemonDetailFromRoom(pokemonId)
                _uiState.value = if (cached != null) {
                    PokemonDetailUiState.Success(cached, fromCache = true)
                } else {
                    PokemonDetailUiState.Error("Sin conexión y sin datos guardados para este Pokémon")
                }
            }
        }
    }
}
