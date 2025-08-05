package com.eunice.miappproductos;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class PanelActivity extends AppCompatActivity {

    Button btnAgregar, btnVerLista, btnCerrar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_panel);

        // Logo y título de bienvenida
        ImageView logo = findViewById(R.id.imgLogo);
        TextView titulo = findViewById(R.id.titulo);
        titulo.setText("Bienvenidos a StockeaApp");

        // Botones
        btnAgregar = findViewById(R.id.btnAgregar);
        btnVerLista = findViewById(R.id.btnVerLista);
        btnCerrar = findViewById(R.id.btnCerrar);

        btnAgregar.setOnClickListener(v -> {
            startActivity(new Intent(PanelActivity.this, AgregarProductoActivity.class));
        });

        btnVerLista.setOnClickListener(v -> {
            startActivity(new Intent(PanelActivity.this, ListaProductosActivity.class));
        });

        btnCerrar.setOnClickListener(v -> {
            Intent intent = new Intent(PanelActivity.this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });
    }
}
