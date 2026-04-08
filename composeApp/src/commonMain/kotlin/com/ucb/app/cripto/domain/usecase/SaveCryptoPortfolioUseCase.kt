package com.ucb.app.cripto.domain.usecase

import com.ucb.app.cripto.domain.model.CryptoModel
import com.ucb.app.cripto.domain.repository.CryptoRepository

class SaveCryptoPortfolioUseCase(
    private val repository: CryptoRepository
) {
    suspend fun invoke(item: CryptoModel) {
        repository.savePortfolioItem(item)
    }
}
