package com.example.sazonapp.interfaz

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.Add

import androidx.compose.material.icons.filled.PlayArrow

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.sazonapp.R


@Preview(showBackground = true)
@Composable
fun MenuApp() {
    val navController = rememberNavController()

    Scaffold(
        bottomBar = { BarraNavegacion(navController) }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "agregar",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("agregar") { Iniciardor() }
            composable("pedidos") { PantallaPedidos() }
            composable("qr") { PantallaQR("https://www.google.com/search?q=casas&rlz=1C1UEAD_esMX1079MX1080&oq=casas&gs_lcrp=EgZjaHJvbWUyEggAEEUYORiDARixAxjJAxiABDINCAEQABiSAxiABBiKBTINCAIQABiSAxiABBiKBTIHCAMQABiABDIHCAQQABiABDIKCAUQABixAxiABDIHCAYQABiABDIHCAcQABiABDIKCAgQABixAxiABDIKCAkQABixAxiABNIBCDExMzNqMGo3qAIAsAIA&sourceid=chrome&ie=UTF-8") }
            composable("menuDisponible") { PantallaConfiguracion() }
        }
    }
}

@Composable
fun BarraNavegacion(navController: NavController) {
    NavigationBar(containerColor = Color(0xFFFFFFFF)) {
        NavigationBarItem(
            selected = false,
            onClick = { navController.navigate("agregar") },
            icon = {
                Icon(
                    painter = painterResource(id = R.drawable.agregar),
                    contentDescription = "Mi ícono",
                    tint = Color(0xFFFF9800),
                    modifier = Modifier.size(40.dp)


                )
            }
        )
        NavigationBarItem(
            selected = false,
            onClick = { navController.navigate("pedidos") },
            icon = {
                Icon(
                    painter = painterResource(id= R.drawable.pedidi),
                    contentDescription = "Pedidos",
                    tint = Color(0xFFFF9800),
                    modifier = Modifier.size(40.dp)
                )
            }
        )
        NavigationBarItem(
            selected = false,
            onClick = { navController.navigate("qr") },
            icon = {
                Icon(
                    painter = painterResource(id = R.drawable.qr),
                    contentDescription = "QR",
                    tint = Color(0xFFFF9800),
                    modifier = Modifier.size(40.dp)
                )
            }
        )
        NavigationBarItem(
            selected = false,
            onClick = { navController.navigate("menuDisponible") },
            icon = {
                Icon(
                    painter = painterResource(R.drawable.plato),
                    contentDescription = "Menú disponible",
                    tint = Color(0xFFFF9800),
                    modifier = Modifier.size(40.dp)
                )
            }
        )
    }
}






