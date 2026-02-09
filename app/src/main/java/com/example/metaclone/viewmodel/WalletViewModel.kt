package com.example.metaclone.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.metaclone.data.Coin
import com.example.metaclone.data.CoinGeckoApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.util.UUID
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class WalletViewModel : ViewModel() {
    private val _coins = MutableStateFlow<List<Coin>>(emptyList())
    val coins: StateFlow<List<Coin>> = _coins

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    init {
        fetchCoins()
    }

    fun fetchCoins() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val retrofit = Retrofit.Builder()
                    .baseUrl("https://api.coingecko.com/")
                    .addConverterFactory(GsonConverterFactory.create())
                    .build()
                val api = retrofit.create(CoinGeckoApi::class.java)
                _coins.value = api.getTopCoins()
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun addCustomToken(name: String, symbol: String, price: Double) {
        val newCoin = Coin(
            id = UUID.randomUUID().toString(),
            symbol = symbol,
            name = name,
            currentPrice = price,
            image = "https://cdn-icons-png.flaticon.com/512/1490/1490231.png",
            priceChange24h = 0.0
        )
        _coins.value = _coins.value + newCoin
    }

    fun getFilteredCoins(query: String): List<Coin> {
        return _coins.value.filter { it.name.contains(query, ignoreCase = true) }
    }
}

