package com.ucb.app.cripto.data.datasource

import com.ucb.app.cripto.data.dto.CryptoDto

interface CryptoRemoteDatasource {
    suspend fun getList(): List<CryptoDto>
}
