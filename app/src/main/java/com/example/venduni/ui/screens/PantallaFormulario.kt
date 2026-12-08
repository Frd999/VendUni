package com.example.venduni.ui.screens

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.venduni.ui.components.CampoTexto
import com.example.venduni.ui.components.EncabezadoConRegreso
import com.example.venduni.ui.components.SelectorCategoria
import com.example.venduni.ui.theme.VendUniTheme
import com.example.venduni.viewmodel.ErroresFormulario
import com.example.venduni.viewmodel.FormularioProducto
import com.example.venduni.viewmodel.ProductoViewModel
import com.example.venduni.viewmodel.aFormulario
import com.example.venduni.viewmodel.validarFormulario

/**
 * Pantalla para PUBLICAR (Create) o EDITAR (Update) un producto.
 * productoId = 0  -> producto nuevo
 * productoId > 0  -> se cargan los datos de ese producto para editarlo
 */
@Composable
fun PantallaFormulario(
    productoId: Int,
    productoViewModel: ProductoViewModel,
    onRegresar: () -> Unit
) {
    val context = LocalContext.current
    val esEdicion = productoId != 0

    // Estado de la pantalla
    var formulario by remember { mutableStateOf(FormularioProducto()) }
    var errores by remember { mutableStateOf(ErroresFormulario()) }
    var intentoGuardar by remember { mutableStateOf(false) }
    var guardando by remember { mutableStateOf(false) }

    // Si estamos editando, cargamos los datos previos del producto una sola vez
    if (esEdicion) {
        val flujoProducto = remember(productoId) { productoViewModel.obtenerProducto(productoId) }
        val productoGuardado by flujoProducto.collectAsState(initial = null)
        var datosCargados by remember { mutableStateOf(false) }

        LaunchedEffect(productoGuardado) {
            val producto = productoGuardado
            if (producto != null && !datosCargados) {
                formulario = producto.aFormulario()
                datosCargados = true
            }
        }
    }

    ContenidoFormulario(
        esEdicion = esEdicion,
        formulario = formulario,
        errores = errores,
        guardando = guardando,
        onFormularioCambia = { nuevoFormulario ->
            formulario = nuevoFormulario
            // Después del primer intento, los errores se actualizan mientras escribe
            if (intentoGuardar) errores = validarFormulario(nuevoFormulario)
        },
        onGuardar = {
            intentoGuardar = true
            val resultado = productoViewModel.guardarProducto(
                formulario = formulario,
                onExito = {
                    val mensaje = if (esEdicion) "Cambios guardados ✅" else "¡Producto publicado! 🎉"
                    Toast.makeText(context, mensaje, Toast.LENGTH_SHORT).show()
                    onRegresar()
                },
                onError = { mensajeError ->
                    guardando = false
                    Toast.makeText(context, mensajeError, Toast.LENGTH_LONG).show()
                }
            )
            errores = resultado
            if (resultado.hayErrores) {
                Toast.makeText(context, "Revisa los campos marcados en rojo", Toast.LENGTH_SHORT).show()
            } else {
                guardando = true
            }
        },
        onRegresar = onRegresar
    )
}

/**
 * Parte visual del formulario (no sabe nada de la base de datos).
 */
@Composable
fun ContenidoFormulario(
    esEdicion: Boolean,
    formulario: FormularioProducto,
    errores: ErroresFormulario,
    guardando: Boolean,
    onFormularioCambia: (FormularioProducto) -> Unit,
    onGuardar: () -> Unit,
    onRegresar: () -> Unit
) {
    Scaffold(
        topBar = {
            EncabezadoConRegreso(
                titulo = if (esEdicion) "Editar producto" else "Publicar producto",
                subtitulo = if (esEdicion) "Actualiza tu información" else "Cuéntale a la uni qué vendes",
                onRegresar = onRegresar
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { paddingInterno ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingInterno)
                .imePadding()
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            TituloSeccion("🛍️ ¿Qué vendes?")

            CampoTexto(
                valor = formulario.nombreProducto,
                onValorCambia = { onFormularioCambia(formulario.copy(nombreProducto = it)) },
                etiqueta = "Nombre del producto *",
                ejemplo = "Ej. Helados de garrafa",
                error = errores.nombreProducto
            )
            CampoTexto(
                valor = formulario.descripcion,
                onValorCambia = { onFormularioCambia(formulario.copy(descripcion = it)) },
                etiqueta = "Descripción *",
                ejemplo = "Sabores, tamaños, dónde te encuentran...",
                error = errores.descripcion,
                unaLinea = false
            )
            CampoTexto(
                valor = formulario.precio,
                onValorCambia = { onFormularioCambia(formulario.copy(precio = it)) },
                etiqueta = "Precio *",
                ejemplo = "25",
                error = errores.precio,
                tipoTeclado = KeyboardType.Decimal,
                prefijo = "$ "
            )
            SelectorCategoria(
                seleccionada = formulario.categoria,
                onSeleccionar = { onFormularioCambia(formulario.copy(categoria = it)) },
                error = errores.categoria
            )

            Spacer(Modifier.height(6.dp))
            TituloSeccion("📲 ¿Cómo te contactan?")

            CampoTexto(
                valor = formulario.nombreVendedor,
                onValorCambia = { onFormularioCambia(formulario.copy(nombreVendedor = it)) },
                etiqueta = "Tu nombre *",
                ejemplo = "Ej. Farid",
                error = errores.nombreVendedor
            )
            CampoTexto(
                valor = formulario.telefono,
                onValorCambia = { texto ->
                    // Solo deja escribir números y máximo 10
                    if (texto.length <= 10 && texto.all { it.isDigit() }) {
                        onFormularioCambia(formulario.copy(telefono = texto))
                    }
                },
                etiqueta = "WhatsApp *",
                ejemplo = "10 dígitos",
                error = errores.telefono,
                tipoTeclado = KeyboardType.Phone
            )
            CampoTexto(
                valor = formulario.instagram,
                onValorCambia = { onFormularioCambia(formulario.copy(instagram = it)) },
                etiqueta = "Instagram (opcional)",
                ejemplo = "tu_usuario",
                error = errores.instagram,
                prefijo = "@"
            )

            Text(text = "* Campos obligatorios", fontSize = 12.sp, color = Color.Gray)

            Button(
                onClick = onGuardar,
                enabled = !guardando,
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
            ) {
                Text(
                    text = if (esEdicion) "Guardar cambios" else "Publicar 🚀",
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
private fun TituloSeccion(texto: String) {
    Text(
        text = texto,
        fontSize = 18.sp,
        fontWeight = FontWeight.Black,
        color = MaterialTheme.colorScheme.primary
    )
}

@Preview(showBackground = true, name = "Formulario vacío")
@Composable
fun FormularioVacioPreview() {
    VendUniTheme {
        ContenidoFormulario(
            esEdicion = false,
            formulario = FormularioProducto(),
            errores = ErroresFormulario(),
            guardando = false,
            onFormularioCambia = {},
            onGuardar = {},
            onRegresar = {}
        )
    }
}

@Preview(showBackground = true, name = "Formulario con errores")
@Composable
fun FormularioErroresPreview() {
    VendUniTheme {
        val formulario = FormularioProducto(precio = "abc", telefono = "771")
        ContenidoFormulario(
            esEdicion = false,
            formulario = formulario,
            errores = validarFormulario(formulario),
            guardando = false,
            onFormularioCambia = {},
            onGuardar = {},
            onRegresar = {}
        )
    }
}
