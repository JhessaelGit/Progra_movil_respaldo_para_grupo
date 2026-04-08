package com.ucb.app.cripto.data.repository

import com.ucb.app.cripto.data.datasource.CryptoRemoteDatasource
import com.ucb.app.cripto.data.datasource.FirebaseManager
import com.ucb.app.cripto.data.mapper.toModel
import com.ucb.app.cripto.domain.model.CryptoModel
import com.ucb.app.cripto.domain.repository.CryptoRepository

class CryptoRepositoryImpl(
    private val remote: CryptoRemoteDatasource,
    private val firebaseManager: FirebaseManager
): CryptoRepository {

    override suspend fun getPortfolio(): List<CryptoModel> {
        return remote.getList().map { it.toModel() }
    }

    override suspend fun savePortfolioItem(item: CryptoModel) {
        firebaseManager.saveData("portfolio/cripto/${item.symbol}", item.priceUsd)
    }
}
