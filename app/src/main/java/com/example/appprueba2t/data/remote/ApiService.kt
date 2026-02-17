package com.example.appprueba2t.data.remote

import com.example.appprueba2t.data.model.Item
import com.example.appprueba2t.data.model.PagedResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {

    @GET("products")
    suspend fun getProducts(
        @Query("page") page: Int = 1
    ): PagedResponse<Item>
}