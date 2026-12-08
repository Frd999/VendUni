package com.example.venduni.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.venduni.data.CATEGORIAS

/**
 * Fila deslizable de "chips" para elegir la categoría del producto.
 */
@Composable
fun SelectorCategoria(
    seleccionada: String,
    onSeleccionar: (String) -> Unit,
    error: String?
) {
    Column {
        Text(
            text = "Categoría *",
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
            color = if (error != null) MaterialTheme.colorScheme.error
            else MaterialTheme.colorScheme.onBackground
        )
        Spacer(Modifier.height(6.dp))
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(CATEGORIAS) { categoria ->
                FilterChip(
                    selected = categoria.nombre == seleccionada,
                    onClick = { onSeleccionar(categoria.nombre) },
                    label = { Text("${categoria.emoji} ${categoria.nombre}") },
                    shape = RoundedCornerShape(50),
                    colors = FilterChipDefaults.filterChipColors(
                        containerColor = Color.White,
                        selectedContainerColor = MaterialTheme.colorScheme.primary,
                        selectedLabelColor = Color.White
                    )
                )
            }
        }
        if (error != null) {
            Text(
                text = error,
                color = MaterialTheme.colorScheme.error,
                fontSize = 12.sp,
                modifier = Modifier.padding(start = 16.dp, top = 4.dp)
            )
        }
    }
}
