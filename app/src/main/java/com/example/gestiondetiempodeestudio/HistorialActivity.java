package com.example.gestiondetiempodeestudio;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.gestiondetiempodeestudio.clase.HistorialAdapter;
import com.example.gestiondetiempodeestudio.model.Historial;

import java.util.ArrayList;

public class HistorialActivity extends AppCompatActivity {

    RecyclerView rvHistorial;
    ArrayList<Historial> listaHistorial;
    HistorialAdapter adapter;
    int idUsuario;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_historial);
        idUsuario = getIntent().getIntExtra("idUsuario", -1);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
                    Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                    v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);return insets;
                });

        Toolbar toolbar = findViewById(R.id.menu_historial);
        toolbar.setTitle("HISTORIAL");
        setSupportActionBar(toolbar);

        rvHistorial = findViewById(R.id.rvHistorial);
        listaHistorial = new ArrayList<>();

        listaHistorial.add(new Historial(
                "Programación", 120  , "12/11/2026", "Estudiar estructuras de datos", 100));

        listaHistorial.add(new Historial(
                "Base de datos", 60, "13/11/2026", "Repasar normalización", 60));

        listaHistorial.add(new Historial(
                "Proyecto de tesis", 180, "14/11/2026", "Avanzar el desarrollo del sistema", 150));

        listaHistorial.add(new Historial(
                "Matemáticas",90,"15/11/2026", "Resolver ejercicios de álgebra", 75));

        listaHistorial.add(new Historial(
                "Inglés",45, "16/11/2026", "Practicar gramática y lectura", 40));


        rvHistorial.setLayoutManager(new LinearLayoutManager(this));

        adapter = new HistorialAdapter(listaHistorial);
        rvHistorial.setAdapter(adapter);
    }


    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.menu_historial, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {

        switch (item.getTitle().toString()) {

            case "Volver al Inicio":
                Log.d("ID_HISTORIAL", "Usuario enviado: " + idUsuario);

                Intent i = new Intent(HistorialActivity.this, Pantalla_Principal.class);
                i.putExtra("idUsuario", idUsuario);
                startActivity(i);
                finish();
                return true;
        }

        return super.onOptionsItemSelected(item);
    }
}
