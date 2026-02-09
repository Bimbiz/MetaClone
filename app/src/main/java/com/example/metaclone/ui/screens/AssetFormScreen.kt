package com.example.metaclone.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.metaclone.viewmodel.WalletViewModel

@Composable
fun AssetFormScreen(viewModel: WalletViewModel, onSave: () -> Unit) {
    var tokenName by remember { mutableStateOf("") }
    var amount by remember { mutableStateOf("") }
    var isTestnet by remember { mutableStateOf(false) }

    val isAmountValid = amount.toDoubleOrNull()?.let { it > 0 } ?: false
    val isNameValid = tokenName.isNotBlank()
    val isInputValid = isAmountValid && isNameValid

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Add New Asset", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(16.dp))

        // Поле ввода имени
        TextField(
            value = tokenName,
            onValueChange = { tokenName = it },
            label = { Text("Token Name") },
            isError = !isNameValid && tokenName.isNotEmpty(),
            modifier = Modifier.fillMaxWidth(),
            supportingText = {
                if (!isNameValid && tokenName.isNotEmpty()) {
                    Text("Name cannot be empty", color = Color.Red)
                }
            }
        )

        Spacer(modifier = Modifier.height(8.dp))

        TextField(
            value = amount,
            onValueChange = { amount = it },
            label = { Text("Amount (USD)") },
            isError = !isAmountValid && amount.isNotEmpty(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            modifier = Modifier.fillMaxWidth(),
            supportingText = {
                if (!isAmountValid && amount.isNotEmpty()) {
                    Text("Enter a valid number greater than 0", color = Color.Red)
                }
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Testnet Asset")
            Switch(checked = isTestnet, onCheckedChange = { isTestnet = it })
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                if (isInputValid) {
                    viewModel.addCustomToken(
                        name = tokenName,
                        symbol = "CUSTOM",
                        price = amount.toDouble()
                    )
                    onSave()
                }
            },
            enabled = isInputValid,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save Asset")
        }
    }
}