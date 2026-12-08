package com.example.venduni.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

/**
 * La base de datos de la app. Se guarda en el celular en un archivo
 * llamado "venduni_db", por eso los datos siguen ahí al cerrar la app
 * y funcionan sin internet.
 */
@Database(entities = [Producto::class], version = 1, exportSchema = false)
abstract class VendUniDatabase : RoomDatabase() {

    abstract fun productoDao(): ProductoDao

    companion object {
        // Solo existe UNA instancia de la base de datos en toda la app (Singleton)
        @Volatile
        private var INSTANCIA: VendUniDatabase? = null

        fun obtenerBaseDeDatos(context: Context): VendUniDatabase {
            return INSTANCIA ?: synchronized(this) {
                val instancia = Room.databaseBuilder(
                    context.applicationContext,
                    VendUniDatabase::class.java,
                    "venduni_db"
                ).build()
                INSTANCIA = instancia
                instancia
            }
        }
    }
}
