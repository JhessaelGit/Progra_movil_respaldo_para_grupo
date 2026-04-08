package com.ucb.app.cripto.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ucb.app.cripto.domain.model.CryptoModel
import com.ucb.app.cripto.domain.usecase.GetCryptoPortfolioUseCase
import com.ucb.app.cripto.domain.usecase.SaveCryptoPortfolioUseCase
import com.ucb.app.cripto.presentation.state.CriptoUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CriptoViewModel(
    private val getCryptoPortfolioUseCase: GetCryptoPortfolioUseCase,
    private val saveCryptoPortfolioUseCase: SaveCryptoPortfolioUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(CriptoUiState())
    val state = _state.asStateFlow()

    init {
        loadPortfolio()
    }

    fun loadPortfolio() {
        _state.update { it.copy(isLoading = true, lastSavedMessage = "") }
        viewModelScope.launch {
            val list = getCryptoPortfolioUseCase.invoke()
            _state.update { it.copy(list = list, isLoading = false) }
        }
    }

    fun saveCrypto(item: CryptoModel) {
        viewModelScope.launch {
            saveCryptoPortfolioUseCase.invoke(item)
            _state.update { it.copy(lastSavedMessage = "Guardado ${item.symbol} en Firebase") }
        }
    }
}
