package com.example.pc01.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import java.text.DecimalFormat

data class Product(
    val name: String,
    val price: Double,
    val category: String,
    val imageUrl: String
)

private val productList = listOf(
    Product(
        name = "Laptop Gamer Pro",
        price = 1500.00,
        category = "Laptop",
        imageUrl = "https://images.pexels.com/photos/1918290/pexels-photo-1918290.jpeg?auto=compress&cs=tinysrgb&w=1260&h=750&dpr=1"
    ),
    Product(
        name = "Smartphone Avanzado",
        price = 999.99,
        category = "Smartphone",
        imageUrl = "https://images.pexels.com/photos/1474234/pexels-photo-1474234.jpeg?auto=compress&cs=tinysrgb&w=1260&h=750&dpr=1"
    ),
    Product(
        name = "Auriculares Inalámbricos",
        price = 199.50,
        category = "Accesorio",
        imageUrl = "https://images.pexels.com/photos/1649771/pexels-photo-1649771.jpeg?auto=compress&cs=tinysrgb&w=1260&h=750&dpr=1"
    ),
    Product(
        name = "Teclado Mecánico RGB",
        price = 120.00,
        category = "Accesorio",
        imageUrl = "https://images.pexels.com/photos/841228/pexels-photo-841228.jpeg?auto=compress&cs=tinysrgb&w=1260&h=750&dpr=1"
    ),
    Product(
        name = "Monitor Curvo 27\"",
        price = 450.00,
        category = "Monitor",
        imageUrl = "https://images.pexels.com/photos/1779487/pexels-photo-1779487.jpeg?auto=compress&cs=tinysrgb&w=1260&h=750&dpr=1"
    ),
    Product(
        name = "Tablet Profesional 10\"",
        price = 350.75,
        category = "Tablet",
        imageUrl = "https://images.pexels.com/photos/1334597/pexels-photo-1334597.jpeg?auto=compress&cs=tinysrgb&w=1260&h=750&dpr=1"
    )
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TechProductsScreen(navController: NavController) {
    val totalAccumulated = productList.sumOf { it.price }
    val df = DecimalFormat("#,##0.00")

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Catálogo de Productos") }
            )
        },
        bottomBar = {
            BottomAppBar(
                containerColor = MaterialTheme.colorScheme.primaryContainer,
                content = {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Total: S/ ${df.format(totalAccumulated)}",
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(start = 16.dp)
                        )
                        Button(
                            onClick = { navController.popBackStack() },
                            modifier = Modifier.padding(end = 16.dp)
                        ) {
                            Text("Volver")
                        }
                    }
                }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(productList) { product ->
                ProductCard(product)
            }
        }
    }
}

@Composable
fun ProductCard(product: Product) {
    val df = DecimalFormat("#,##0.00")
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier.padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = product.imageUrl,
                contentDescription = product.name,
                modifier = Modifier.size(100.dp),
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(product.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text("Categoría: ${product.category}", style = MaterialTheme.typography.bodySmall)
                Text("Precio: S/ ${df.format(product.price)}", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}
