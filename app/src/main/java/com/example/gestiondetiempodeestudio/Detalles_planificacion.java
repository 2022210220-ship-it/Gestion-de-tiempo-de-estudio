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

public class Detalles_planificacion extends AppCompatActivity {
    TextView tvNombreAsignaturaPla,tvNombreTareaPla,tvFechaSesionPla,tvDuracionPla;
    Button btnVolverDetallePlanificacion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detalles_planificacion);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tvNombreAsignaturaPla=findViewById(R.id.tvNombreAsignaturaPla);
        tvNombreTareaPla=findViewById(R.id.tvNombreTareaPla);
        tvFechaSesionPla=findViewById(R.id.tvFechaSesionPla);
        tvDuracionPla=findViewById(R.id.tvDuracionPla);
        btnVolverDetallePlanificacion=findViewById(R.id.btnVolverDetallePlanificacion);

        String asignatura=getIntent().getStringExtra("idAsignaturaProyecto");
        String tarea=getIntent().getStringExtra("nombreTarea");
        String fecha=getIntent().getStringExtra("fechaSesion");
        String duracion=getIntent().getStringExtra("duracionPrevistaMinutos");

        tvNombreAsignaturaPla.setText(asignatura);
        tvNombreTareaPla.setText(tarea);
        tvFechaSesionPla.setText(fecha);
        tvDuracionPla.setText(duracion);


        btnVolverDetallePlanificacion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(Detalles_planificacion.this,Planificacion.class);
                startActivity(i);
            }
        });
    }
}