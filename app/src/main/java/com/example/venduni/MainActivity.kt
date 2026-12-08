package com.example.venduni

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.venduni.navigation.NavegacionVendUni
import com.example.venduni.ui.theme.VendUniTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            VendUniTheme {
                // Toda la app vive dentro del sistema de navegación
                NavegacionVendUni()
            }
        }
    }
}
