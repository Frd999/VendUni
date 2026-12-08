package com.example.venduni.ui.components

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

/**
 * Diálogo reutilizable para pedir confirmación antes de una acción
 * importante (por ejemplo, eliminar). Siempre permite cancelar.
 */
@Composable
fun DialogoConfirmacion(
    emoji: String,
    titulo: String,
    mensaje: String,
    textoConfirmar: String,
    onConfirmar: () -> Unit,
    onCancelar: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onCancelar, // tocar afuera también cancela
        icon = { Text(text = emoji, style = MaterialTheme.typography.displaySmall) },
        title = { Text(text = titulo, fontWeight = FontWeight.Black) },
        text = { Text(text = mensaje) },
        confirmButton = {
            Button(
                onClick = onConfirmar,
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.tertiary)
            ) {
                Text(text = textoConfirmar, fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = {
            TextButton(onClick = onCancelar) {
                Text(text = "Cancelar")
            }
        },
        shape = RoundedCornerShape(24.dp)
    )
}
