package com.example.gestiondetiempodeestudio;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Crear_objetivos extends AppCompatActivity {
    TextView tvVolverObjetivo;
    int idUsuario;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_crear_objetivos);
        idUsuario = getIntent().getIntExtra("idUsuario", -1);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        tvVolverObjetivo=findViewById(R.id.tvVolverObjetivo);

        Toolbar toolbar = findViewById(R.id.menu_objetivos);
        toolbar.setTitle("OBJETIVOS");
        setSupportActionBar(toolbar);


        tvVolverObjetivo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

    }

    public boolean onCreateOptionsMenu (Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.menu_objetivos, menu);
        return true;
    }
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {

        switch (item.getTitle().toString()) {
            case "Volver al Inicio":

                Intent i = new Intent(Crear_objetivos.this, Pantalla_Principal.class);
                i.putExtra("idUsuario", idUsuario);
                startActivity(i);
                finish();
                return true;
        }

        return super.onOptionsItemSelected(item);
    }
}