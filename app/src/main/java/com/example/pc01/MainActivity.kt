package com.example.pc01

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.pc01.navigation.AppNavigation // Se importa la navegación que creamos
import com.example.pc01.ui.theme.PC01Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PC01Theme {
                // El Surface ahora envuelve directamente a AppNavigation
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Aquí llamamos a nuestra navegación principal.
                    // Esto reemplaza el código de plantilla que mostraba "Hello Android!".
                    AppNavigation()
                }
            }
        }
    }
}
