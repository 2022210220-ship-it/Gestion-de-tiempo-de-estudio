
package com.example.gestiondetiempodeestudio;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.gestiondetiempodeestudio.clase.ObjetivoAdapter;
import com.example.gestiondetiempodeestudio.model.Objetivo;

import java.util.ArrayList;

public class Objective extends AppCompatActivity {
    Button btn_crear_objetivos;

    RecyclerView rvObjetivos;
    ArrayList<Objetivo> listaObjetivos;
    ObjetivoAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_objetivo);

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main), (v, insets) -> {
                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars());

                    v.setPadding(systemBars.left, systemBars.top,
                            systemBars.right, systemBars.bottom);

                    return insets;
                });
         btn_crear_objetivos=findViewById(R.id.btn_crear_objetivos);

         btn_crear_objetivos.setOnClickListener(new View.OnClickListener() {
             @Override
             public void onClick(View v) {
                 Intent i = new Intent(Objective.this,Crear_objetivos.class);
                 startActivity(i);
             }
         });


        Toolbar toolbar = findViewById(R.id.menu_objetivos);
        toolbar.setTitle("OBJETIVOS");
        setSupportActionBar(toolbar);

        rvObjetivos = findViewById(R.id.rvObjetivos);
        listaObjetivos = new ArrayList<>();


        listaObjetivos.add(new Objetivo(1, 1, "Aprobar el ciclo",
                "Obtener buenas calificaciones."));

        listaObjetivos.add(new Objetivo(2, 1, "Mejorar mi promedio",
               "Alcanzar un promedio de 16."));

        listaObjetivos.add(new Objetivo(3, 1, "Dominar programación",
                "Aprender a desarrollar aplicaciones."));

        rvObjetivos.setLayoutManager(new LinearLayoutManager(this));

        adapter = new ObjetivoAdapter(listaObjetivos);
        rvObjetivos.setAdapter(adapter);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.menu_objetivos, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {

        switch (item.getTitle().toString()) {
            case "Volver al Inicio":

                Intent i = new Intent(Objective.this,
                        Pantalla_Principal.class);

                startActivity(i);
                finish();
                return true;
        }

        return super.onOptionsItemSelected(item);
    }
}
