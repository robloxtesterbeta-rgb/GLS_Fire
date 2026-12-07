package com.glsfire.market

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Security
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = darkColorScheme(primary = Color(0xFF3B82F6))) {
                MainApp()
            }
        }
    }
}

data class Product(val id: Int, val title: String, val price: Double, val category: String)

@Composable
fun MainApp() {
    var currentTab by remember { mutableIntStateOf(0) }
    var balance by remember { mutableStateOf(1500.0) }
    val products = remember {
        mutableStateListOf(
            Product(1, "Robux 1000 (Вход)", 450.0, "Roblox"),
            Product(2, "Telegram Premium 3 мес", 800.0, "Telegram"),
            Product(3, "Robux 400 (Подарком)", 220.0, "Roblox"),
            Product(4, "Telegram Stars 100", 120.0, "Telegram")
        )
    }

    Scaffold(
        bottomBar = {
            NavigationBar(containerColor = Color(0xFF1E293B)) {
                NavigationBarItem(icon = { Icon(Icons.Default.Home, null) }, label = { Text("Маркет") }, selected = currentTab == 0, onClick = { currentTab = 0 })
                NavigationBarItem(icon = { Icon(Icons.Default.AccountBalanceWallet, null) }, label = { Text("Кошелек") }, selected = currentTab == 1, onClick = { currentTab = 1 })
                NavigationBarItem(icon = { Icon(Icons.Default.Security, null) }, label = { Text("Админ") }, selected = currentTab == 2, onClick = { currentTab = 2 })
            }
        }
    ) { padding ->
        Box(modifier = Modifier.padding(padding).fillMaxSize().background(Color(0xFF0F172A))) {
            when (currentTab) {
                0 -> MarketScreen(products, balance)
                1 -> WalletScreen(balance, onDeposit = { balance += 1000.0 })
                2 -> AdminScreen(products, onAddProduct = { products.add(it) })
            }
        }
    }
}

@Composable
fun MarketScreen(products: List<Product>, balance: Double) {
    LazyColumn(modifier = Modifier.padding(16.dp)) {
        item {
            // Красивая шапка с градиентом
            Box(modifier = Modifier.fillMaxWidth().height(120.dp).background(
                Brush.linearGradient(listOf(Color(0xFF3B82F6), Color(0xFF8B5CF6))),
                RoundedCornerShape(16.dp)
            ), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("GLS FIRE MARKET", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                    Text("Баланс: ${"%.2f".format(balance)} ₽", color = Color.White, fontSize = 18.sp)
                }
            }
            Spacer(modifier = Modifier.height(24.dp))
            Text("Популярные товары", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(12.dp))
        }
        items(products) { product ->
            Card(
                modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF1E293B)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Row(modifier = Modifier.padding(16.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Column {
                        Text(product.title, color = Color.White, fontWeight = FontWeight.Bold)
                        Text(product.category, color = Color.Gray, fontSize = 12.sp)
                    }
                    Text("${product.price} ₽", color = Color(0xFF00FF00), fontWeight = FontWeight.Bold, fontSize = 18.sp)
                }
            }
        }
    }
}

@Composable
fun WalletScreen(balance: Double, onDeposit: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Text("Мой Кошелек", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(24.dp))
        Card(colors = CardDefaults.cardColors(containerColor = Color(0xFF1E293B)), shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(32.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Доступно средств", color = Color.Gray)
                Text("${"%.2f".format(balance)} ₽", color = Color.White, fontSize = 40.sp, fontWeight = FontWeight.Bold)
            }
        }
        Spacer(modifier = Modifier.height(32.dp))
        Button(onClick = onDeposit, modifier = Modifier.fillMaxWidth().height(56.dp), colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF3B82F6)), shape = RoundedCornerShape(12.dp)) {
            Text("Пополнить (Демо)", fontSize = 18.sp)
        }
    }
}

@Composable
fun AdminScreen(products: MutableList<Product>, onAddProduct: (Product) -> Unit) {
    var title by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Панель управления", color = Color.Red, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(24.dp))
        Text("Добавить новый товар", color = Color.White)
        OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Название") }, modifier = Modifier.fillMaxWidth().padding(top = 8.dp))
        OutlinedTextField(value = price, onValueChange = { price = it }, label = { Text("Цена") }, modifier = Modifier.fillMaxWidth().padding(top = 8.dp))
        Button(
            onClick = {
                if (title.isNotBlank() && price.isNotBlank()) {
                    onAddProduct(Product(products.size + 1, title, price.toDoubleOrNull() ?: 0.0, "Admin"))
                    title = ""
                    price = ""
                }
            },
            modifier = Modifier.fillMaxWidth().padding(top = 16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF8B5CF6))
        ) {
            Text("Опубликовать")
        }
    }
                                                                         }
