package com.example.venduni.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.venduni.data.Producto
import com.example.venduni.data.emojiDeCategoria
import com.example.venduni.ui.theme.VendUniTheme
import java.util.Locale

/**
 * Tarjeta reutilizable que muestra un producto en la lista.
 */
@Composable
fun ProductoCard(
    producto: Producto,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // "Ícono" de la categoría
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Text(text = emojiDeCategoria(producto.categoria), fontSize = 28.sp)
            }

            Spacer(Modifier.width(12.dp))

            // Nombre, vendedor y categoría
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = producto.nombreProducto,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = "por ${producto.nombreVendedor}",
                    fontSize = 13.sp,
                    color = Color.Gray,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = producto.categoria.uppercase(),
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            Spacer(Modifier.width(8.dp))
            EtiquetaPrecio(precio = producto.precio)
        }
    }
}

/**
 * Etiqueta amarilla con el precio (también se reutiliza en el detalle).
 */
@Composable
fun EtiquetaPrecio(precio: Double, modifier: Modifier = Modifier) {
    Text(
        text = formatearPrecio(precio),
        modifier = modifier
            .clip(RoundedCornerShape(50))
            .background(MaterialTheme.colorScheme.secondary)
            .padding(horizontal = 12.dp, vertical = 6.dp),
        fontWeight = FontWeight.Black,
        color = MaterialTheme.colorScheme.onSecondary
    )
}

// 25.0 -> "$25"   |   12.5 -> "$12.50"
fun formatearPrecio(precio: Double): String =
    if (precio % 1.0 == 0.0) "\$${precio.toInt()}"
    else "\$" + String.format(Locale.US, "%.2f", precio)

@Preview
@Composable
fun ProductoCardPreview() {
    VendUniTheme {
        ProductoCard(
            producto = Producto(
                id = 1,
                nombreProducto = "Helados de garrafa",
                descripcion = "Fresa, limón y vainilla",
                precio = 25.0,
                categoria = "Postres",
                nombreVendedor = "Farid",
                telefono = "7711234567"
            ),
            onClick = {}
        )
    }
}
