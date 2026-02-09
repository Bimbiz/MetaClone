package com.example.metaclone.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.metaclone.ui.components.CoinCard
import com.example.metaclone.viewmodel.WalletViewModel

@Composable
fun PortfolioScreen(viewModel: WalletViewModel) {
    val coins by viewModel.coins.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()

    Box(modifier = Modifier.fillMaxSize()) {
        if (isLoading) {
            CircularProgressIndicator(modifier = Modifier.align(androidx.compose.ui.Alignment.Center))
        }

        AnimatedVisibility(
            visible = coins.isNotEmpty(),
            enter = fadeIn() + expandVertically()
        ) {
            LazyColumn(contentPadding = PaddingValues(bottom = 80.dp)) {
                items(coins) { coin ->
                    CoinCard(coin = coin)
                }
            }
        }
    }
}