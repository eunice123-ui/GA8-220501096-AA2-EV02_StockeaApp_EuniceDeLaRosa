package com.eunice.miappproductos;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

import java.util.ArrayList;
import java.util.List;

public class DBHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "productos.db";
    private static final int DATABASE_VERSION = 1;

    public DBHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Tabla de productos
        String sqlProductos = "CREATE TABLE productos (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "codigo TEXT," +
                "nombre TEXT," +
                "categoria TEXT," +
                "cantidad INTEGER," +
                "precio REAL," +
                "proveedor TEXT," +
                "descripcion TEXT," +
                "fecha TEXT)";
        db.execSQL(sqlProductos);

        // Tabla de usuarios
        String sqlUsuarios = "CREATE TABLE usuarios (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "nombre TEXT," +
                "correo TEXT UNIQUE," +
                "clave TEXT)";
        db.execSQL(sqlUsuarios);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS productos");
        db.execSQL("DROP TABLE IF EXISTS usuarios");
        onCreate(db);
    }

    // Insertar producto
    public void insertarProducto(Producto p) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("codigo", p.codigo);
        values.put("nombre", p.nombre);
        values.put("categoria", p.categoria);
        values.put("cantidad", p.cantidad);

        try {
            double precio = Double.parseDouble(p.precio);
            values.put("precio", precio);
        } catch (NumberFormatException e) {
            Log.e("DBHelper", "Error al convertir precio: " + p.precio);
            values.put("precio", 0.0);
        }

        values.put("proveedor", p.proveedor);
        values.put("descripcion", p.descripcion);
        values.put("fecha", p.fecha);

        long resultado = db.insert("productos", null, values);
        Log.d("DBHelper", "Producto insertado con ID: " + resultado);
        db.close();
    }

    // Obtener todos los productos
    public List<Producto> obtenerTodosLosProductos() {
        List<Producto> productos = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM productos", null);

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
                String codigo = cursor.getString(cursor.getColumnIndexOrThrow("codigo"));
                String nombre = cursor.getString(cursor.getColumnIndexOrThrow("nombre"));
                String categoria = cursor.getString(cursor.getColumnIndexOrThrow("categoria"));
                int cantidad = cursor.getInt(cursor.getColumnIndexOrThrow("cantidad"));
                String precio = String.valueOf(cursor.getDouble(cursor.getColumnIndexOrThrow("precio")));
                String proveedor = cursor.getString(cursor.getColumnIndexOrThrow("proveedor"));
                String descripcion = cursor.getString(cursor.getColumnIndexOrThrow("descripcion"));
                String fecha = cursor.getString(cursor.getColumnIndexOrThrow("fecha"));

                productos.add(new Producto(id, codigo, nombre, categoria, cantidad, precio, proveedor, descripcion, fecha));
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return productos;
    }

    // Actualizar producto
    public boolean actualizarProducto(int id, String nombre, String codigo, String categoria,
                                      int cantidad, double precio, String proveedor,
                                      String descripcion, String fecha) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("nombre", nombre);
        values.put("codigo", codigo);
        values.put("categoria", categoria);
        values.put("cantidad", cantidad);
        values.put("precio", precio);
        values.put("proveedor", proveedor);
        values.put("descripcion", descripcion);
        values.put("fecha", fecha);

        if (id == -1) {
            Log.e("DBHelper", "ID inválido para actualización");
            return false;
        }

        int filasAfectadas = db.update("productos", values, "id = ?", new String[]{String.valueOf(id)});
        Log.d("DBHelper", "Filas actualizadas: " + filasAfectadas);
        return filasAfectadas > 0;
    }

    // Registrar usuario
    public boolean registrarUsuario(String nombre, String correo, String clave) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("nombre", nombre);
        values.put("correo", correo);
        values.put("clave", clave);

        long resultado = db.insert("usuarios", null, values);
        return resultado != -1;
    }

    // Validar login
    public boolean validarUsuario(String correo, String clave) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM usuarios WHERE correo = ? AND clave = ?", new String[]{correo, clave});
        boolean existe = cursor.moveToFirst();
        cursor.close();
        return existe;
    }
}
