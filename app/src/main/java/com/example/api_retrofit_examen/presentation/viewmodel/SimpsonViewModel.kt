package com.example.api_retrofit_examen.presentation.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.api_retrofit_examen.data.model.CharacterDto
import com.example.api_retrofit_examen.data.remote.SimpsonsNetwork
import com.example.api_retrofit_examen.data.repository.SimpsonsRepository
import kotlinx.coroutines.launch

class SimpsonsViewModel : ViewModel() {

    private val repository = SimpsonsRepository(SimpsonsNetwork.api)

    var state by mutableStateOf<UiState<List<CharacterDto>>>(UiState.Loading)
        private set

    init {
        loadProducts()
    }

    fun loadProducts() {
        viewModelScope.launch {
            state = UiState.Loading
            state = try {
                UiState.Success(repository.getProducts())
            } catch (e: Exception) {
                UiState.Error(e.message ?: "Error cargando productos")
            }
        }
    }
}