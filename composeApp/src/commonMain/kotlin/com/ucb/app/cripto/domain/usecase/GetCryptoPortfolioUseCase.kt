package com.ucb.app.cripto.domain.usecase

import com.ucb.app.cripto.domain.model.CryptoModel
import com.ucb.app.cripto.domain.repository.CryptoRepository

class GetCryptoPortfolioUseCase(
    private val repository: CryptoRepository
) {
    suspend fun invoke(): List<CryptoModel> {
        return repository.getPortfolio()
    }
}
