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
import com.example.gestiondetiempodeestudio.clase.PlanificacionAdapter;
import com.example.gestiondetiempodeestudio.model.AsignaturaProyecto;
import com.example.gestiondetiempodeestudio.model.SesionPlanificada;
import com.example.gestiondetiempodeestudio.model.SesionPlanificada;
import com.example.gestiondetiempodeestudio.clase.PlanificacionAdapter;

import java.util.ArrayList;

public class Planificacion extends AppCompatActivity {
Button btnNueva_planificacion;
    RecyclerView rvPlanificacion;
    ArrayList<SesionPlanificada> listaPlanificacion;
    PlanificacionAdapter adapter;
    int idUsuario;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_planificacion);
        idUsuario = getIntent().getIntExtra("idUsuario", -1);
        Toast.makeText(
                this,
                "ID en Planificacion: " + idUsuario,
                Toast.LENGTH_LONG
        ).show();
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnNueva_planificacion=findViewById(R.id.btnNueva_planificacion);

        btnNueva_planificacion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i =new Intent(Planificacion.this,Crear_planificacion.class);
                i.putExtra("idUsuario", idUsuario);
                startActivity(i);
            }
        });

        Toolbar toolbar = findViewById(R.id.menu_planificacion);
        toolbar.setTitle("PLANIFICACION");
        setSupportActionBar(toolbar);

        rvPlanificacion = findViewById(R.id.rvPlanificacion);
        listaPlanificacion = new ArrayList<>();

      rvPlanificacion.setLayoutManager(new LinearLayoutManager(this));

        adapter = new PlanificacionAdapter(listaPlanificacion);
        rvPlanificacion.setAdapter(adapter);
        listaPlanificacion.add(new SesionPlanificada(1, 1, "Estudiar programación", "2026-11-12"));

        listaPlanificacion.add(new SesionPlanificada(2, 2, "Repasar base de datos", "2026-11-13"));
        listaPlanificacion.add(new SesionPlanificada(3, 3, "Avanzar proyecto de tesis", "2026-11-14" ));

        listaPlanificacion.add(new SesionPlanificada(4, 1, "Resolver ejercicios de Java", "2026-11-15"));

        adapter.notifyDataSetChanged();

    }

    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.menu_planificacion, menu);
        return true;
    }

    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        switch (item.getTitle().toString()) {
            case "Volver al Inicio":

                Intent i =new Intent(Planificacion.this,Pantalla_Principal.class);
                i.putExtra("idUsuario", idUsuario);
                startActivity(i);
        }

        return super.onOptionsItemSelected(item);
    }
}