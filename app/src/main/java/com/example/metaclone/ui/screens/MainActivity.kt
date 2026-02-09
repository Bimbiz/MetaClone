package com.example.metaclone.ui.screens

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Wallet
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.*
import com.example.metaclone.viewmodel.WalletViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MetaCloneApp()
        }
    }
}

@Composable
fun MetaCloneApp() {
    val navController = rememberNavController()
    val viewModel: WalletViewModel = viewModel()

    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Wallet, "Portfolio") },
                    label = { Text("Portfolio") },
                    selected = true,
                    onClick = { navController.navigate("portfolio") }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Add, "Add") },
                    label = { Text("Add Asset") },
                    selected = false,
                    onClick = { navController.navigate("form") }
                )
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "portfolio",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("portfolio") { PortfolioScreen(viewModel) }
            composable("form") {
                AssetFormScreen(viewModel = viewModel, onSave = {
                    navController.navigate("portfolio") {
                        popUpTo("portfolio") { inclusive = true }
                    }
                })
            }
        }
    }
}