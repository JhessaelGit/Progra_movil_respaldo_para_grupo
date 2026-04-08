package com.ucb.app.cripto.domain.model

data class CryptoModel(
    val symbol: String,
    val name: String,
    val priceUsd: String,
    val changePercent24h: String,
    val imageUrl: String
)
