package com.example.sazonapp

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.sazonapp.interfaz.Iniciardor
import com.example.sazonapp.interfaz.MenuApp
import com.example.sazonapp.interfaz.PantallaAgregar
import com.example.sazonapp.server.HttpService
import com.example.sazonapp.ui.theme.SazonAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        //  Esto asegura que se muestren la hora, batería, etc.
        window.setDecorFitsSystemWindows(false)

        //  Esto permite que el contenido se dibuje hasta los bordes si lo deseas
        enableEdgeToEdge()

        // Aquí va tu contenido Compose
        setContent {
            SazonAppTheme {
                MenuApp()
            }
        }

        // ✅ Inicia el servidor local
        val intent = Intent(this, HttpService::class.java)
        startService(intent)
    }
}





