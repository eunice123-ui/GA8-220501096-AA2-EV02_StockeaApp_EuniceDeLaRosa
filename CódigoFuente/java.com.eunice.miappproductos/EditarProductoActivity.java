package com.eunice.miappproductos;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Button;
import android.widget.Toast;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Calendar;

public class EditarProductoActivity extends AppCompatActivity {

    EditText etNombre, etCodigo, etCategoria, etCantidad, etPrecio, etProveedor, etDescripcion, etFecha;
    Button btnGuardar;
    int productoId = -1; // ID del producto a editar

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_editar_producto);

        // Referencias de los campos
        etNombre = findViewById(R.id.etNombre);
        etCodigo = findViewById(R.id.etCodigo);
        etCategoria = findViewById(R.id.etCategoria);
        etCantidad = findViewById(R.id.etCantidad);
        etPrecio = findViewById(R.id.etPrecio);
        etProveedor = findViewById(R.id.etProveedor);
        etDescripcion = findViewById(R.id.etDescripcion);
        etFecha = findViewById(R.id.etFecha);
        btnGuardar = findViewById(R.id.btnGuardar);

        // Selector de fecha
        etFecha.setOnClickListener(v -> {
            Calendar calendar = Calendar.getInstance();
            int year = calendar.get(Calendar.YEAR);
            int month = calendar.get(Calendar.MONTH);
            int day = calendar.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog datePickerDialog = new DatePickerDialog(
                    EditarProductoActivity.this,
                    (view, selectedYear, selectedMonth, selectedDay) -> {
                        String fechaSeleccionada = selectedDay + "/" + (selectedMonth + 1) + "/" + selectedYear;
                        etFecha.setText(fechaSeleccionada);
                    },
                    year, month, day
            );
            datePickerDialog.show();
        });

        // Recibir datos del producto
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            productoId = extras.getInt("id", -1);
            Log.d("EditarProducto", "ID recibido: " + productoId);

            etNombre.setText(extras.getString("nombre", ""));
            etCodigo.setText(extras.getString("codigo", ""));
            etCategoria.setText(extras.getString("categoria", ""));
            etCantidad.setText(String.valueOf(extras.getInt("cantidad", 0)));
            etPrecio.setText(extras.getString("precio", ""));
            etProveedor.setText(extras.getString("proveedor", ""));
            etDescripcion.setText(extras.getString("descripcion", ""));
            etFecha.setText(extras.getString("fecha", ""));
        } else {
            Toast.makeText(this, "No se recibieron datos del producto", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // Guardar cambios
        btnGuardar.setOnClickListener(v -> {
            String nombre = etNombre.getText().toString().trim();
            String codigo = etCodigo.getText().toString().trim();
            String categoria = etCategoria.getText().toString().trim();
            String cantidadStr = etCantidad.getText().toString().trim();
            String precioStr = etPrecio.getText().toString().trim();
            String proveedor = etProveedor.getText().toString().trim();
            String descripcion = etDescripcion.getText().toString().trim();
            String fecha = etFecha.getText().toString().trim();

            // Validación
            if (nombre.isEmpty() || codigo.isEmpty() || categoria.isEmpty() || cantidadStr.isEmpty() ||
                    precioStr.isEmpty() || proveedor.isEmpty() || descripcion.isEmpty() || fecha.isEmpty()) {
                Toast.makeText(this, "Por favor completa todos los campos", Toast.LENGTH_SHORT).show();
                return;
            }

            int cantidad;
            double precio;

            try {
                cantidad = Integer.parseInt(cantidadStr);
                precio = Double.parseDouble(precioStr);
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Cantidad o precio inválidos", Toast.LENGTH_SHORT).show();
                return;
            }

            // Actualizar en la base de datos
            DBHelper dbHelper = new DBHelper(this);
            boolean actualizado = dbHelper.actualizarProducto(
                    productoId,
                    nombre,
                    codigo,
                    categoria,
                    cantidad,
                    precio,
                    proveedor,
                    descripcion,
                    fecha
            );

            if (actualizado) {
                Toast.makeText(this, "Producto actualizado correctamente", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Error al actualizar el producto", Toast.LENGTH_SHORT).show();
                Log.e("EditarProducto", "Falló la actualización. ID: " + productoId);
            }
        });
    }
}
