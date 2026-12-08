# VendUni 🛍️

**Lo que se vende en tu uni.** VendUni es una aplicación móvil para Android donde los estudiantes que venden algo en la universidad (comida, postres, bebidas, papelería, accesorios…) publican sus productos con su precio y su contacto, para que los demás alumnos puedan encontrarlos y escribirles por WhatsApp o Instagram.

Proyecto de la materia **Programación para Móviles II**: aplicación CRUD con persistencia de datos local.

**Autor:** Jose Farid Garcia Martinez · Grupo 4_02
**Universidad Politécnica de Pachuca** · TIID

---

## ✨ Funcionalidades

| Operación | Cómo se hace en la app |
|---|---|
| **Create** | Botón **"＋ Vender algo"** → formulario → **Publicar** |
| **Read** | La pantalla de inicio lista todos los productos; al tocar uno se ve su detalle |
| **Update** | Detalle → **Editar** → el formulario se abre con los datos previos → **Guardar cambios** |
| **Delete** | Detalle → **Eliminar** → diálogo de confirmación (con opción de cancelar) |

- Validación de campos obligatorios y formatos: precio numérico mayor a 0, WhatsApp de 10 dígitos y usuario de Instagram válido.
- Mensajes de éxito y error con Toasts, sin cerrar la app ante fallas.
- Los datos se guardan en el dispositivo con **Room** y se conservan al cerrar y volver a abrir la app.
- Todo el CRUD funciona **sin conexión a internet**. Solo los botones de WhatsApp e Instagram requieren internet para abrir esas apps.

## 🛠️ Tecnologías

- Android Studio
- Kotlin
- Jetpack Compose + Material 3
- Room (SQLite) con KSP
- Navigation Compose
- ViewModel + Kotlin Coroutines / Flow

## 📁 Estructura del proyecto

```
com.example.venduni
├── data/                    → Acceso a datos
│   ├── Producto.kt          → Entidad (tabla "productos")
│   ├── ProductoDao.kt       → Operaciones CRUD (consultas SQL)
│   ├── VendUniDatabase.kt   → Base de datos Room (Singleton)
│   ├── ProductoRepository.kt→ Intermediario entre lógica y datos
│   └── Categorias.kt        → Categorías y sus emojis
├── viewmodel/               → Lógica de negocio
│   ├── ProductoViewModel.kt → Guardar, actualizar, eliminar y listar
│   └── FormularioProducto.kt→ Validaciones del formulario
├── navigation/
│   └── NavegacionVendUni.kt → Rutas entre pantallas
├── ui/
│   ├── components/          → Componentes reutilizables
│   ├── screens/             → Inicio, Formulario y Detalle
│   └── theme/               → Colores y tema de VendUni
└── MainActivity.kt
```

La app sigue una arquitectura por capas: la **interfaz** (`ui`) solo dibuja, el **ViewModel** contiene la lógica y las validaciones, y la capa de **datos** (`data`) es la única que accede a la base de datos.

## ▶️ Cómo ejecutarla

1. Clona el repositorio y ábrelo en Android Studio.
2. Espera el Gradle Sync.
3. Ejecuta la app en un emulador o celular con Android 7.0 (API 24) o superior.

También puedes instalar directamente el archivo APK incluido en la entrega.
