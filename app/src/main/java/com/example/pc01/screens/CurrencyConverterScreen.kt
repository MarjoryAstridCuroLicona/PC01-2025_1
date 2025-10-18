package com.example.pc01.screens

import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue


import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import java.text.DecimalFormat

@Composable
fun CurrencyConverterScreen(navController: NavController) {
    var amount by remember { mutableStateOf("") }
    var conversionType by remember { mutableStateOf("USD a PEN") }
    var result by remember { mutableStateOf("") }
    val usdToPenRate = 3.80

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Conversor de Divisas", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = amount,
            onValueChange = { amount = it },
            label = { Text("Monto a convertir") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(16.dp))
        Text("Tipo de Conversión:")
        Row(verticalAlignment = Alignment.CenterVertically) {
            RadioButton(
                selected = conversionType == "USD a PEN",
                onClick = { conversionType = "USD a PEN" }
            )
            Text("USD a PEN")
            Spacer(modifier = Modifier.width(16.dp))
            RadioButton(
                selected = conversionType == "PEN a USD",
                onClick = { conversionType = "PEN a USD" }
            )
            Text("PEN a USD")
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(onClick = {
            val amountToConvert = amount.toDoubleOrNull()
            if (amountToConvert != null) {
                val convertedAmount = if (conversionType == "USD a PEN") {
                    amountToConvert * usdToPenRate
                } else {
                    amountToConvert / usdToPenRate
                }
                val symbol = if (conversionType == "USD a PEN") "PEN" else "USD"
                val df = DecimalFormat("#,##0.00")
                result = "Resultado: ${df.format(convertedAmount)} $symbol"
            } else {
                result = "Por favor, ingrese un monto válido."
            }
        }) {
            Text("Convertir")
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (result.isNotEmpty()) {
            Text(result, style = MaterialTheme.typography.bodyLarge)
        }

        Spacer(modifier = Modifier.weight(1f))
        Button(onClick = { navController.popBackStack() }) {
            Text("Volver al Menú")
        }
    }
}
