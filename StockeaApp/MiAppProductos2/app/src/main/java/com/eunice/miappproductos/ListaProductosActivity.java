package com.eunice.miappproductos;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class ListaProductosActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ProductoAdapter adapter;
    private List<Producto> listaProductos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista_productos);

        // Logo y título
        ImageView logo = findViewById(R.id.imgLogo);
        TextView titulo = findViewById(R.id.titulo);
        titulo.setText("Lista de Productos");

        // Botón volver
        Button btnVolver = findViewById(R.id.btnVolver);
        btnVolver.setOnClickListener(v -> {
            Intent intent = new Intent(this, PanelActivity.class);
            startActivity(intent);
            finish();
        });

        // Configurar RecyclerView
        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Cargar productos al iniciar
        cargarProductos();

        // Verificar si hay mensaje de actualización
        String mensaje = getIntent().getStringExtra("mensaje");
        if (mensaje != null && !mensaje.isEmpty()) {
            Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        cargarProductos(); // Recargar productos al volver
    }

    private void cargarProductos() {
        DBHelper dbHelper = new DBHelper(this);
        listaProductos = dbHelper.obtenerTodosLosProductos();
        adapter = new ProductoAdapter(listaProductos);
        recyclerView.setAdapter(adapter);
    }
}
