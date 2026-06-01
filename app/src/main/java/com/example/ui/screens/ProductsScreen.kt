package com.example.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.api.Product

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductsScreen(onBack: () -> Unit) {
    var selectedBrand by remember { mutableStateOf("All") }
    val brands = listOf("All", "Telkomsel", "Indosat", "XL", "Tri")
    
    val products = remember(selectedBrand) { getDummyProducts(selectedBrand) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Katalog Produk", color = MaterialTheme.colorScheme.onPrimary) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali", tint = MaterialTheme.colorScheme.onPrimary)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.primary)
            )
        }
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding).fillMaxSize()) {
            LazyRow(
                modifier = Modifier.fillMaxWidth().padding(8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(brands) { brand ->
                    FilterChip(
                        selected = selectedBrand == brand,
                        onClick = { selectedBrand = brand },
                        label = { Text(brand) }
                    )
                }
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(horizontal = 8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(products) { product ->
                    ProductCard(product)
                }
            }
        }
    }
}

@Composable
fun ProductCard(product: Product) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = product.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(text = product.brand, color = MaterialTheme.colorScheme.secondary)
                Text(
                    text = formatter.format(product.price),
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

fun getDummyProducts(brand: String): List<Product> {
    val all = listOf(
        Product(1, "Telkomsel Data 5GB", "TSEL5", 25000, "Telkomsel"),
        Product(2, "Telkomsel Data 10GB", "TSEL10", 45000, "Telkomsel"),
        Product(3, "Indosat Freedom 3GB", "ISAT3", 15000, "Indosat"),
        Product(4, "XL Xtra Combo 5GB", "XL5", 30000, "XL"),
        Product(5, "Tri Kuota 2GB", "TRI2", 12000, "Tri")
    )
    return if (brand == "All") all else all.filter { it.brand == brand }
}
