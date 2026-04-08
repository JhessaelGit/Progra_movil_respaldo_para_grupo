package com.ucb.app.cripto.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class CryptoDto(
    val symbol: String,
    val name: String,
    val priceUsd: String,
    val changePercent24h: String,
    val imageUrl: String
)
