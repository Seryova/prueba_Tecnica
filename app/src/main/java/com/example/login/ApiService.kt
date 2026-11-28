package com.example.login

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

interface ApiService {
    // GET "plano": sin headers ni parámetros, como pide el ejercicio
    @GET("user/statements")
    suspend fun getStatements(): StatementResponse
}

object ApiClient {
    private const val BASE_URL =
        "https://91f7b927-de7a-401b-8a73-f0fd9b35764d.mock.pstmn.io/"

    val api: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}