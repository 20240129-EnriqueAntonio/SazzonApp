package com.example.sazonapp.interfaz

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberAsyncImagePainter





import coil.compose.rememberAsyncImagePainter
import com.example.sazonapp.interfaz.RepositorioPlatillos.listaPlatillos
import io.netty.util.internal.InternalThreadLocalMap.remove

// Modelo de datos
data class Platillo(
    val nombre: String,
    val precio: String,
    val descripcion: String,

)

// Repositorio compartido
object RepositorioPlatillos {
    val listaPlatillos = mutableStateListOf<Platillo>()
}

//  Pantalla principal
@Composable
fun Iniciardor() {
    var mostrarFormulario by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(WindowInsets.statusBars.asPaddingValues())

            .padding(30.dp),

    ) {
        if (!mostrarFormulario) {
            Button(
                onClick = { mostrarFormulario = true },
                modifier = Modifier.align(Alignment.End),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF9800))
            ) {
                Text("🔒 Añadir nuevo platillo", color = Color.White)
            }

            Spacer(modifier = Modifier.height(24.dp))

            if (RepositorioPlatillos.listaPlatillos.isNotEmpty()) {
                Text(
                    "📋 Platillos agregados:",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
                Lista()
            }
        } else {
            PantallaAgregar(
                onAgregarFinalizado = {
                    mostrarFormulario = false
                }
            )
        }
    }
}

// Formulario para agregar platillo
@Composable
fun PantallaAgregar(onAgregarFinalizado: () -> Unit) {
    var selectedImageUri by remember { mutableStateOf<Uri?>(null) }
    var nombreP by remember { mutableStateOf("") }
    var precio by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }



    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            Text(
                "🔒 Añadir nuevo platillo",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFFF9800),
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(20.dp))

            OutlinedTextField(
                value = nombreP,
                onValueChange = { nombreP = it },
                label = { Text("Nombre del platillo o bebida:") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(25.dp)
            )
            Spacer(modifier = Modifier.height(10.dp))

            OutlinedTextField(
                value = precio,
                onValueChange = { precio = it },
                label = { Text("Precio:") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(25.dp)
            )
            Spacer(modifier = Modifier.height(10.dp))

            OutlinedTextField(
                value = description,
                onValueChange = { description = it },
                label = { Text("Descripción:") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(25.dp)
            )
            Spacer(modifier = Modifier.height(20.dp))





            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    val nuevoPlatillo = Platillo(
                        nombre = nombreP,
                        precio = precio,
                        descripcion = description,
                        //imagenUri = selectedImageUri
                    )
                    RepositorioPlatillos.listaPlatillos.add(nuevoPlatillo)

                    // Limpia los campos
                    nombreP = ""
                    precio = ""
                    description = ""
                    selectedImageUri = null

                    // Cierra el formulario
                    onAgregarFinalizado()
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF9800)),
                shape = RoundedCornerShape(30.dp)
            ) {
                Text("Agregar", color = Color.White)
            }
        }
    }
}
//  Tarjeta individual
@Composable
fun Cardss(platillo: Platillo) {
    Card(
        modifier = Modifier
            .padding(8.dp)
            .fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(6.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth()
        ) {
            // Nombre y botón en fila
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Text(
                    text = platillo.nombre,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp,
                    color = Color.Black,
                    modifier = Modifier.weight(1f),
                    textAlign = TextAlign.Start
                )

                Button(
                    onClick = { RepositorioPlatillos.listaPlatillos.remove(platillo) },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFEF6C00)),
                    contentPadding = PaddingValues(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "Eliminar",
                        tint = Color.White
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Precio
            Row {
                Text(
                    "Precio:",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    color = Color.Black
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    "💲${platillo.precio}",
                    fontSize = 16.sp,
                    color = Color.Black
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            // Descripción
            Row {
                Text(
                    "Descripción:",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    color = Color.Black
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    platillo.descripcion,
                    fontSize = 14.sp,
                    color = Color.Black
                )
            }
        }
    }
}


//  Cuadrícula de tarjetas
@Composable
fun Lista() {
    val platillos = RepositorioPlatillos.listaPlatillos

    LazyVerticalGrid(
        columns = GridCells.Fixed(1),
        modifier = Modifier
            .fillMaxSize()
            .padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(platillos.size) { index ->
            Cardss(platillos[index])
        }
    }
}

