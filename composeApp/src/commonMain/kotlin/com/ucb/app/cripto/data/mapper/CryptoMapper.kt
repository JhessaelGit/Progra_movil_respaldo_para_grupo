package com.ucb.app.cripto.data.mapper

import com.ucb.app.cripto.data.dto.CryptoDto
import com.ucb.app.cripto.domain.model.CryptoModel

fun CryptoDto.toModel() = CryptoModel(
    symbol = symbol,
    name = name,
    priceUsd = priceUsd,
    changePercent24h = changePercent24h,
    imageUrl = imageUrl
)
