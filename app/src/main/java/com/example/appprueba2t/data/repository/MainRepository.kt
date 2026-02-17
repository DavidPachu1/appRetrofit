package com.example.appprueba2t.data.repository

import com.example.appprueba2t.data.remote.ApiService
import com.example.appprueba2t.data.model.Item

class MainRepository(private val api: ApiService) {
    suspend fun getProducts(page: Int = 1): List<Item> =
        api.getProducts(page).results
}