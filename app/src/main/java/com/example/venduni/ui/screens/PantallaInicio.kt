package com.example.venduni.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.venduni.R
import com.example.venduni.data.Producto
import com.example.venduni.ui.components.EstadoVacio
import com.example.venduni.ui.components.ProductoCard
import com.example.venduni.ui.theme.VendUniTheme

/**
 * Pantalla principal (READ): muestra todos los productos guardados.
 */
@Composable
fun PantallaInicio(
    productos: List<Producto>,
    onAgregarClick: () -> Unit,
    onProductoClick: (Int) -> Unit
) {
    Scaffold(
        topBar = { EncabezadoInicio(totalProductos = productos.size) },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = onAgregarClick,
                shape = RoundedCornerShape(20.dp),
                containerColor = MaterialTheme.colorScheme.secondary,
                contentColor = MaterialTheme.colorScheme.onSecondary
            ) {
                Text(text = "＋  Vender algo", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { paddingInterno ->
        if (productos.isEmpty()) {
            EstadoVacio(
                emoji = "🛒",
                titulo = "Aún no hay nada a la venta",
                mensaje = "Sé el primero en publicar lo que vendes en la uni",
                modifier = Modifier.padding(paddingInterno)
            )
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingInterno),
                contentPadding = PaddingValues(start = 16.dp, top = 16.dp, end = 16.dp, bottom = 96.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(productos, key = { it.id }) { producto ->
                    ProductoCard(
                        producto = producto,
                        onClick = { onProductoClick(producto.id) }
                    )
                }
            }
        }
    }
}

/**
 * Encabezado morado con el nombre de la app.
 */
@Composable
private fun EncabezadoInicio(totalProductos: Int) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp))
            .background(MaterialTheme.colorScheme.primary)
            .statusBarsPadding()
            .padding(horizontal = 20.dp, vertical = 20.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Image(
                painter = painterResource(id = R.drawable.logo_venduni),
                contentDescription = "Logo de VendUni",
                modifier = Modifier.size(44.dp)
            )
            Spacer(Modifier.width(10.dp))
            Text(
                text = "VendUni",
                fontSize = 34.sp,
                fontWeight = FontWeight.Black,
                color = Color.White
            )
        }
        Text(
            text = "¿Qué se te antoja hoy? 👀",
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.secondary
        )
        Spacer(Modifier.height(10.dp))
        Text(
            text = if (totalProductos == 1) "1 producto publicado"
            else "$totalProductos productos publicados",
            fontSize = 13.sp,
            color = Color.White.copy(alpha = 0.8f)
        )
    }
}

@Preview(showBackground = true, name = "Inicio con productos")
@Composable
fun PantallaInicioPreview() {
    VendUniTheme {
        PantallaInicio(
            productos = listOf(
                Producto(1, "Helados de garrafa", "Fresa y limón", 25.0, "Postres", "Farid", "7711234567"),
                Producto(2, "Tortas de jamón", "Con todo", 35.0, "Comida", "Ana", "7717654321"),
                Producto(3, "Plumas de gel", "Varios colores", 12.5, "Papelería", "Luis", "7710000000")
            ),
            onAgregarClick = {},
            onProductoClick = {}
        )
    }
}

@Preview(showBackground = true, name = "Inicio vacío")
@Composable
fun PantallaInicioVaciaPreview() {
    VendUniTheme {
        PantallaInicio(productos = emptyList(), onAgregarClick = {}, onProductoClick = {})
    }
}
