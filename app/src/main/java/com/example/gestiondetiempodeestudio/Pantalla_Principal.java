package com.example.gestiondetiempodeestudio;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Pantalla_Principal extends AppCompatActivity {
    Button btnAsignatura,btnObjetivos,btnPlanificacion,btnPonodoro,btnIniciar;
    int idUsuario;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_pantalla_principal);
        idUsuario = getIntent().getIntExtra("idUsuario", -1);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
       btnAsignatura=findViewById(R.id.btnAsignatura);
       btnObjetivos=findViewById(R.id.btnObjetivos);
       btnPlanificacion=findViewById(R.id.btnPlanificacion);
       btnPonodoro=findViewById(R.id.btnPonodoro);
        btnIniciar=findViewById(R.id.btnIniciar);



        Toolbar toolbar=findViewById(R.id.menu_inicio);
        toolbar.setTitle("Gestion de Estudio");
        toolbar.setTitleTextColor(Color.WHITE);
        setSupportActionBar(toolbar);


        btnAsignatura.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(Pantalla_Principal.this, Asignatura.class);
                i.putExtra("idUsuario", idUsuario);

                startActivity(i);
            }
        });

        btnObjetivos.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i2=new Intent(Pantalla_Principal.this, Objective.class);
                i2.putExtra("idUsuario", idUsuario);
                startActivity(i2);
            }
        });

        btnPlanificacion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i3=new Intent(Pantalla_Principal.this, Planificacion.class);
                i3.putExtra("idUsuario", idUsuario);
                startActivity(i3);
            }
        });

        btnPonodoro.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i4=new Intent(Pantalla_Principal.this, Configuracion_Pomodoro.class);
                i4.putExtra("idUsuario", idUsuario);
                startActivity(i4);
            }
        });

        btnIniciar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i5=new Intent(Pantalla_Principal.this, Iniciar_pomodoro.class);
                i5.putExtra("idUsuario", idUsuario);
                startActivity(i5);
            }
        });


    }
    public boolean onCreateOptionsMenu (Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.menu_inicial, menu);
        return true;
    }
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {

        switch (item.getTitle().toString()) {

            case "Historial":
                Log.d("ID_HISTORIAL", "Usuario enviado: " + idUsuario);

                Intent i = new Intent(Pantalla_Principal.this, HistorialActivity.class);
                i.putExtra("idUsuario", idUsuario);
                startActivity(i);
                return true;

            case "Cerrar Sesion" :
                Intent cerrar = new Intent(Pantalla_Principal.this, LoginActivity.class);
                cerrar.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(cerrar);
                finish();
                return true;


        }

        return super.onOptionsItemSelected(item);
    }
}