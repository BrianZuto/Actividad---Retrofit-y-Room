package com.example.retrofityroom.ui.screens.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import androidx.paging.filter
import com.example.retrofityroom.domain.model.Pokemon
import com.example.retrofityroom.domain.model.PokemonType
import com.example.retrofityroom.domain.repository.PokemonRepository
import com.example.retrofityroom.util.ConnectivityObserver
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PokemonListViewModel @Inject constructor(
    private val repository: PokemonRepository,
    private val connectivityObserver: ConnectivityObserver
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedTypeId = MutableStateFlow<Int?>(null)
    val selectedTypeId: StateFlow<Int?> = _selectedTypeId.asStateFlow()

    private val _types = MutableStateFlow<List<PokemonType>>(emptyList())
    val types: StateFlow<List<PokemonType>> = _types.asStateFlow()

    val isOnline: StateFlow<Boolean> = connectivityObserver.isOnline
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = connectivityObserver.isCurrentlyOnline()
        )

    @OptIn(ExperimentalCoroutinesApi::class)
    val pokemonPagingData: Flow<PagingData<Pokemon>> = combine(
        _selectedTypeId, _searchQuery, isOnline
    ) { typeId, query, online -> Triple(typeId, query, online) }
        .flatMapLatest { (typeId, query, online) ->
            if (online) {
                val baseFlow = if (typeId == null) {
                    repository.getPokemonPaginated()
                } else {
                    repository.getPokemonByType(typeId)
                }
                if (query.isBlank()) {
                    baseFlow
                } else {
                    baseFlow.map { pagingData ->
                        pagingData.filter { it.name.contains(query.trim(), ignoreCase = true) }
                    }
                }
            } else {
                repository.getPokemonPaginatedOffline(query)
            }
        }
        .cachedIn(viewModelScope)

    init {
        loadTypes()
        viewModelScope.launch {
            isOnline.collect { online ->
                if (online && _types.value.isEmpty()) loadTypes()
            }
        }
    }

    fun onSearchQueryChange(query: String) { _searchQuery.value = query }

    fun onTypeSelected(typeId: Int?) {
        _selectedTypeId.value = typeId
        _searchQuery.value = ""
    }

    private fun loadTypes() {
        viewModelScope.launch {
            try {
                _types.value = repository.getPokemonTypes()
            } catch (e: Exception) {
                try {
                    _types.value = repository.getPokemonTypesFromRoom()
                } catch (e2: Exception) {
                    // No hay tipos disponibles
                }
            }
        }
    }
}
