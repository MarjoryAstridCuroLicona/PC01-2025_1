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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DogAgeCalculatorScreen(navController: NavController) {
    var humanAge by remember { mutableStateOf("") }
    var selectedSize by remember { mutableStateOf("Pequeño") }
    var dogAgeResult by remember { mutableStateOf("") }
    var isError by remember { mutableStateOf(false) }
    val sizes = listOf("Pequeño", "Mediano", "Grande")
    var expanded by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Calculadora de Edad Canina", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = humanAge,
            onValueChange = {
                humanAge = it
                isError = it.toIntOrNull()?.let { age -> age <= 0 } ?: (it.isNotEmpty())
            },
            label = { Text("Edad del perro (años humanos)") },
            isError = isError,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true
        )
        if (isError) {
            Text("La edad debe ser un número positivo.", color = MaterialTheme.colorScheme.error)
        }

        Spacer(modifier = Modifier.height(16.dp))

        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = !expanded }
        ) {
            TextField(
                readOnly = true,
                value = selectedSize,
                onValueChange = { },
                label = { Text("Tamaño del perro") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                modifier = Modifier.menuAnchor()
            )
            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                sizes.forEach { selectionOption ->
                    DropdownMenuItem(
                        text = { Text(selectionOption) },
                        onClick = {
                            selectedSize = selectionOption
                            expanded = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(onClick = {
            val age = humanAge.toIntOrNull()
            if (age != null && age > 0) {
                val multiplier = when (selectedSize) {
                    "Pequeño" -> 5
                    "Mediano" -> 6
                    else -> 7 // Grande
                }
                dogAgeResult = "¡Tu perro tiene ${age * multiplier} años perrunos! ¡Guau!"
            } else {
                isError = true
            }
        }) {
            Text("Calcular Edad")
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (dogAgeResult.isNotEmpty()) {
            Text(dogAgeResult, style = MaterialTheme.typography.bodyLarge)
        }

        Spacer(modifier = Modifier.weight(1f))
        Button(onClick = { navController.popBackStack() }) {
            Text("Volver al Menú")
        }
    }
}

