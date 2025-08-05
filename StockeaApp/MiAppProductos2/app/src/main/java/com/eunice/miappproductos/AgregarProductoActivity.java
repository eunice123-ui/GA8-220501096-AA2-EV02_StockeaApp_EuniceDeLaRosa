package com.eunice.miappproductos;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Calendar;

public class AgregarProductoActivity extends AppCompatActivity {

    EditText etNombre, etCodigo, etFecha, etCategoria, etCantidad, etPrecio, etProveedor, etDescripcion;
    Button btnGuardar, btnLimpiar, btnVolver;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_agregar_producto);

        // Referencias
        etNombre = findViewById(R.id.etNombre);
        etCodigo = findViewById(R.id.etCodigo);
        etFecha = findViewById(R.id.etFecha);
        etCategoria = findViewById(R.id.etCategoria);
        etCantidad = findViewById(R.id.etCantidad);
        etPrecio = findViewById(R.id.etPrecio);
        etProveedor = findViewById(R.id.etProveedor);
        etDescripcion = findViewById(R.id.etDescripcion);

        btnGuardar = findViewById(R.id.btnGuardar);
        btnLimpiar = findViewById(R.id.btnLimpiar);
        btnVolver = findViewById(R.id.btnVolver);

        // 📅 Mostrar calendario al tocar el campo de fecha
        etFecha.setOnClickListener(v -> {
            Calendar calendar = Calendar.getInstance();
            int year = calendar.get(Calendar.YEAR);
            int month = calendar.get(Calendar.MONTH);
            int day = calendar.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog datePickerDialog = new DatePickerDialog(
                    AgregarProductoActivity.this,
                    (view, selectedYear, selectedMonth, selectedDay) -> {
                        String fechaSeleccionada = selectedDay + "/" + (selectedMonth + 1) + "/" + selectedYear;
                        etFecha.setText(fechaSeleccionada);
                    },
                    year, month, day
            );
            datePickerDialog.show();
        });

        // ✅ Guardar en la base de datos
        btnGuardar.setOnClickListener(v -> {
            String nombre = etNombre.getText().toString().trim();
            String codigo = etCodigo.getText().toString().trim();
            String fecha = etFecha.getText().toString().trim();
            String categoria = etCategoria.getText().toString().trim();
            String cantidadStr = etCantidad.getText().toString().trim();
            String precioStr = etPrecio.getText().toString().trim();
            String proveedor = etProveedor.getText().toString().trim();
            String descripcion = etDescripcion.getText().toString().trim();

            if (nombre.isEmpty() || codigo.isEmpty() || fecha.isEmpty() || categoria.isEmpty() ||
                    cantidadStr.isEmpty() || precioStr.isEmpty() || proveedor.isEmpty() || descripcion.isEmpty()) {
                Toast.makeText(this, "Por favor completa todos los campos", Toast.LENGTH_SHORT).show();
                return;
            }

            int cantidad = Integer.parseInt(cantidadStr);
            double precio = Double.parseDouble(precioStr);

            Producto nuevoProducto = new Producto(
                    0,
                    codigo,
                    nombre,
                    categoria,
                    cantidad,
                    String.valueOf(precio),
                    proveedor,
                    descripcion,
                    fecha
            );

            DBHelper dbHelper = new DBHelper(this);
            dbHelper.insertarProducto(nuevoProducto);

            Toast.makeText(this, "Producto guardado: " + nombre, Toast.LENGTH_SHORT).show();

            // Ir a la lista de productos
            Intent intent = new Intent(this, ListaProductosActivity.class);
            startActivity(intent);
            finish();
        });

        // Limpiar
        btnLimpiar.setOnClickListener(v -> {
            etNombre.setText("");
            etCodigo.setText("");
            etFecha.setText("");
            etCategoria.setText("");
            etCantidad.setText("");
            etPrecio.setText("");
            etProveedor.setText("");
            etDescripcion.setText("");
        });

        // Volver al panel
        btnVolver.setOnClickListener(v -> {
            Intent intent = new Intent(this, PanelActivity.class);
            startActivity(intent);
            finish();
        });
    }
}
