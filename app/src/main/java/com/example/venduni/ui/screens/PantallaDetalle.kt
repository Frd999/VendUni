package com.example.venduni.ui.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.venduni.data.Producto
import com.example.venduni.data.emojiDeCategoria
import com.example.venduni.ui.components.DialogoConfirmacion
import com.example.venduni.ui.components.EncabezadoConRegreso
import com.example.venduni.ui.components.EstadoVacio
import com.example.venduni.ui.components.EtiquetaPrecio
import com.example.venduni.ui.theme.VendUniTheme
import com.example.venduni.viewmodel.ProductoViewModel

private val VerdeWhatsApp = Color(0xFF25D366)

/**
 * Pantalla de detalle: muestra un producto, el contacto del vendedor
 * y los botones para EDITAR (Update) y ELIMINAR (Delete).
 */
@Composable
fun PantallaDetalle(
    productoId: Int,
    productoViewModel: ProductoViewModel,
    onRegresar: () -> Unit,
    onEditar: (Int) -> Unit
) {
    val context = LocalContext.current
    val uriHandler = LocalUriHandler.current

    var producto by remember { mutableStateOf<Producto?>(null) }
    var cargando by remember { mutableStateOf(true) }
    var mostrarDialogoEliminar by remember { mutableStateOf(false) }

    // Escuchamos el producto en la base de datos: si se edita, esta pantalla se actualiza sola
    LaunchedEffect(productoId) {
        productoViewModel.obtenerProducto(productoId).collect { productoGuardado ->
            producto = productoGuardado
            cargando = false
        }
    }

    // Abre WhatsApp o Instagram; si el celular no puede abrir el enlace, avisa sin cerrar la app
    fun abrirEnlace(url: String) {
        try {
            uriHandler.openUri(url)
        } catch (e: Exception) {
            Toast.makeText(context, "No se pudo abrir el enlace", Toast.LENGTH_SHORT).show()
        }
    }

    ContenidoDetalle(
        producto = producto,
        cargando = cargando,
        onRegresar = onRegresar,
        onEditar = { producto?.let { onEditar(it.id) } },
        onEliminar = { mostrarDialogoEliminar = true },
        onWhatsApp = { telefono -> abrirEnlace("https://wa.me/52$telefono") },
        onInstagram = { usuario -> abrirEnlace("https://instagram.com/$usuario") }
    )

    // Confirmación antes de eliminar
    val productoActual = producto
    if (mostrarDialogoEliminar && productoActual != null) {
        DialogoConfirmacion(
            emoji = "🗑️",
            titulo = "¿Eliminar producto?",
            mensaje = "Se borrará \"${productoActual.nombreProducto}\" y ya no aparecerá en VendUni. Esta acción no se puede deshacer.",
            textoConfirmar = "Eliminar",
            onConfirmar = {
                mostrarDialogoEliminar = false
                productoViewModel.eliminarProducto(
                    producto = productoActual,
                    onExito = {
                        Toast.makeText(context, "Producto eliminado 🗑️", Toast.LENGTH_SHORT).show()
                        onRegresar()
                    },
                    onError = { mensajeError ->
                        Toast.makeText(context, mensajeError, Toast.LENGTH_LONG).show()
                    }
                )
            },
            onCancelar = { mostrarDialogoEliminar = false }
        )
    }
}

/**
 * Parte visual del detalle (no sabe nada de la base de datos).
 */
@Composable
fun ContenidoDetalle(
    producto: Producto?,
    cargando: Boolean,
    onRegresar: () -> Unit,
    onEditar: () -> Unit,
    onEliminar: () -> Unit,
    onWhatsApp: (String) -> Unit,
    onInstagram: (String) -> Unit
) {
    Scaffold(
        topBar = {
            EncabezadoConRegreso(
                titulo = "Detalle",
                subtitulo = producto?.categoria ?: "Producto",
                onRegresar = onRegresar
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { paddingInterno ->
        when {
            cargando -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingInterno),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
                }
            }

            producto == null -> {
                EstadoVacio(
                    emoji = "🔎",
                    titulo = "Producto no encontrado",
                    mensaje = "Puede que ya se haya eliminado",
                    modifier = Modifier.padding(paddingInterno)
                )
            }

            else -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingInterno)
                        .verticalScroll(rememberScrollState())
                        .padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // Imagen principal: el emoji de la categoría en grande
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(150.dp)
                            .clip(RoundedCornerShape(28.dp))
                            .background(MaterialTheme.colorScheme.primaryContainer),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = emojiDeCategoria(producto.categoria), fontSize = 80.sp)
                    }

                    // Nombre y precio
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = producto.nombreProducto,
                                fontSize = 26.sp,
                                fontWeight = FontWeight.Black
                            )
                            Text(
                                text = "por ${producto.nombreVendedor}",
                                fontSize = 15.sp,
                                color = Color.Gray
                            )
                        }
                        EtiquetaPrecio(precio = producto.precio)
                    }

                    // Descripción
                    TarjetaSeccion(titulo = "📝 Descripción") {
                        Text(text = producto.descripcion, fontSize = 15.sp)
                    }

                    // Contacto
                    TarjetaSeccion(titulo = "📲 Contacta al vendedor") {
                        Button(
                            onClick = { onWhatsApp(producto.telefono) },
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = VerdeWhatsApp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(text = "💬  WhatsApp · ${producto.telefono}", fontWeight = FontWeight.Bold)
                        }
                        if (producto.instagram.isNotBlank()) {
                            Spacer(Modifier.height(8.dp))
                            Button(
                                onClick = { onInstagram(producto.instagram) },
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.tertiary),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(text = "📸  Instagram · @${producto.instagram}", fontWeight = FontWeight.Bold)
                            }
                        }
                    }

                    // Acciones del CRUD
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        OutlinedButton(
                            onClick = onEditar,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(52.dp)
                        ) {
                            Text(text = "✏️  Editar", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                        }
                        Button(
                            onClick = onEliminar,
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.tertiary),
                            modifier = Modifier
                                .weight(1f)
                                .height(52.dp)
                        ) {
                            Text(text = "🗑️  Eliminar", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun TarjetaSeccion(titulo: String, contenido: @Composable () -> Unit) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = titulo,
                fontSize = 16.sp,
                fontWeight = FontWeight.Black,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(Modifier.height(8.dp))
            contenido()
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PantallaDetallePreview() {
    VendUniTheme {
        ContenidoDetalle(
            producto = Producto(
                id = 1,
                nombreProducto = "Helados de garrafa",
                descripcion = "Fresa, limón y vainilla. Me encuentras en el edificio B de 10 a 2.",
                precio = 25.0,
                categoria = "Postres",
                nombreVendedor = "Farid",
                telefono = "7711234567",
                instagram = "farid.gmtz"
            ),
            cargando = false,
            onRegresar = {},
            onEditar = {},
            onEliminar = {},
            onWhatsApp = {},
            onInstagram = {}
        )
    }
}
