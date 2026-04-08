package com.ucb.app.cripto.data.service

import com.ucb.app.cripto.data.datasource.CryptoRemoteDatasource
import com.ucb.app.cripto.data.dto.CryptoDto
import kotlinx.coroutines.delay

class CryptoService: CryptoRemoteDatasource {
    override suspend fun getList(): List<CryptoDto> {
        delay(250)
        return listOf(
            CryptoDto(
                symbol = "BTC",
                name = "Bitcoin",
                priceUsd = "56,120.40",
                changePercent24h = "+2.3%",
                imageUrl = "https://assets.coingecko.com/coins/images/1/large/bitcoin.png"
            ),
            CryptoDto(
                symbol = "ETH",
                name = "Ethereum",
                priceUsd = "3,540.20",
                changePercent24h = "+1.8%",
                imageUrl = "https://assets.coingecko.com/coins/images/279/large/ethereum.png"
            ),
            CryptoDto(
                symbol = "USDT",
                name = "Tether",
                priceUsd = "1.00",
                changePercent24h = "+0.01%",
                imageUrl = "https://assets.coingecko.com/coins/images/325/large/Tether-logo.png"
            )
        )
    }
}
