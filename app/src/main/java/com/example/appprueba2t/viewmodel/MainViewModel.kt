package com.example.appprueba2t.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.appprueba2t.data.model.Item
import com.example.appprueba2t.data.remote.RetrofitClient
import com.example.appprueba2t.data.repository.MainRepository
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {

    private val repository = MainRepository(RetrofitClient.api)

    var estado by mutableStateOf<UiState<List<Item>>>(UiState.Loading)
        private set

    init {
        cargarProducto()
    }

    fun cargarProducto(page: Int = 1) {
        viewModelScope.launch {
            estado = UiState.Loading
            estado = try {
                UiState.Success(repository.getProducts(page))
            } catch (e: Exception) {
                UiState.Error(e.message ?: "Error cargando productos")
            }
        }
    }

}