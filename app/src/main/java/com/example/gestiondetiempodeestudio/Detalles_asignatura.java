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

public class Detalles_asignatura extends AppCompatActivity {
    TextView txtDetalleNombre, txtDetalleDescripcion, txtDetalleTipo;
    Button btnVolverDetalle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detalles_asignatura);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        txtDetalleNombre = findViewById(R.id.txtDetalleNombre);
        txtDetalleDescripcion = findViewById(R.id.txtDetalleDescripcion);
        txtDetalleTipo = findViewById(R.id.txtDetalleTipo);
        btnVolverDetalle = findViewById(R.id.btnVolverDetalle);


        String nombre = getIntent().getStringExtra("nombre");
        String descripcion = getIntent().getStringExtra("descripcion");
        String tipo = getIntent().getStringExtra("tipo");


        txtDetalleNombre.setText(nombre);
        txtDetalleDescripcion.setText(descripcion);
        txtDetalleTipo.setText(tipo);

        btnVolverDetalle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i =new Intent(Detalles_asignatura.this,Asignatura.class);
                startActivity(i);
            }
        });
    }
}