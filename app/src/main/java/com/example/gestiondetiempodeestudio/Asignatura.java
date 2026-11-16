package com.example.gestiondetiempodeestudio;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.gestiondetiempodeestudio.clase.AsignaturaAdapter;
import com.example.gestiondetiempodeestudio.model.AsignaturaProyecto;

import java.util.ArrayList;

public class Asignatura extends AppCompatActivity {
    Button btn_crear_asignatura;

    RecyclerView rvAsignaturas;
    ArrayList<AsignaturaProyecto> listaAsignaturas;
    AsignaturaAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_asignatura);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        btn_crear_asignatura=findViewById(R.id.btn_crear_asignatura);

        btn_crear_asignatura.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(Asignatura.this,Crear_asignatura.class);
                startActivity(i);

            }
        });


        Toolbar toolbar=findViewById(R.id.menu_asignatura);
        toolbar.setTitle("ASIGNATURA");
        setSupportActionBar(toolbar);

        rvAsignaturas = findViewById(R.id.rvAsignaturas);
        listaAsignaturas = new ArrayList<>();
        rvAsignaturas.setLayoutManager(new LinearLayoutManager(this));
        adapter = new AsignaturaAdapter(listaAsignaturas);
        rvAsignaturas.setAdapter(adapter);

        listaAsignaturas.add(new AsignaturaProyecto(1, "Estudio de álgebra y geometría", "Matemáticas", "Asignatura"));
        listaAsignaturas.add(new AsignaturaProyecto(2, "Desarrollo de aplicaciones móviles", "Programación", "Asignatura"));
        listaAsignaturas.add(new AsignaturaProyecto(3, "Administración de bases de datos", "Base de datos", "Asignatura"));
        adapter.notifyDataSetChanged();
    }

    public boolean onCreateOptionsMenu (Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.menu_asignatura, menu);
        return true;
    }
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        switch (item.getTitle().toString()) {
            case "Volver al Inicio":

                Intent i =new Intent(Asignatura.this,Pantalla_Principal.class);
                startActivity(i);
        }

        return super.onOptionsItemSelected(item);
    }

}