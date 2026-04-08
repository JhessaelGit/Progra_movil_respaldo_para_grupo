package com.ucb.app.cripto.domain.repository

import com.ucb.app.cripto.domain.model.CryptoModel

interface CryptoRepository {
    suspend fun getPortfolio(): List<CryptoModel>
    suspend fun savePortfolioItem(item: CryptoModel)
}
