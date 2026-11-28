package com.example.login

import com.google.gson.annotations.SerializedName

data class StatementResponse(
    @SerializedName("statement") val statement: List<Statement> = emptyList()
)

data class Statement(
    @SerializedName("description") val description: String,
    @SerializedName("date") val date: String,
    @SerializedName("amount") val amount: String,
    @SerializedName("type") val type: String,      // "DEBIT" o "CREDIT"
    @SerializedName("currency") val currency: String
)