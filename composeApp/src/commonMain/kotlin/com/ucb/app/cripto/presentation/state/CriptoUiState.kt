package com.ucb.app.cripto.presentation.state

import com.ucb.app.cripto.domain.model.CryptoModel

data class CriptoUiState(
    val list: List<CryptoModel> = emptyList(),
    val isLoading: Boolean = false,
    val lastSavedMessage: String = ""
)
