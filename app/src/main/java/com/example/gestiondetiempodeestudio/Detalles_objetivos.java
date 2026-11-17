package com.example.gestiondetiempodeestudio;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Detalles_objetivos extends AppCompatActivity {
    TextView tvDetalleNombreObj,tvDetalleAsignaturaObj,tvDetalleDescripcionObj;
    Button btnVolverDetalleObjetivo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detalles_objetivos);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        tvDetalleNombreObj=findViewById(R.id.tvDetalleNombreObj);
        tvDetalleAsignaturaObj=findViewById(R.id.tvDetalleAsignaturaObj);
        tvDetalleDescripcionObj=findViewById(R.id.tvDetalleDescripcionObj);
        btnVolverDetalleObjetivo=findViewById(R.id.btnVolverDetalleObjetivo);

        String nombre=getIntent().getStringExtra("nombre");
        String asignatura=getIntent().getStringExtra("asignatura");
        String descripcion=getIntent().getStringExtra("descripcion");


        tvDetalleNombreObj.setText(nombre);
        tvDetalleAsignaturaObj.setText(asignatura);
        tvDetalleDescripcionObj.setText(descripcion);

        btnVolverDetalleObjetivo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i =new Intent(Detalles_objetivos.this,Objective.class);
                startActivity(i);
            }
        });

    }
}