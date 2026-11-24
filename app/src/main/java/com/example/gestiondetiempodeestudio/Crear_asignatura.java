package com.example.gestiondetiempodeestudio;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.Request;
import com.android.volley.toolbox.JsonObjectRequest;
import com.example.gestiondetiempodeestudio.negocio.AsignaturaService;
import com.example.gestiondetiempodeestudio.network.ApiConfig;
import com.example.gestiondetiempodeestudio.network.VolleySingleton;

import org.json.JSONObject;

public class Crear_asignatura extends AppCompatActivity {
    TextView tvVolverAsignatura;
    EditText etNombreAsig, etDescripcionAsig;
    Spinner spnTiposAsig;
    Button btnGuardar_asignatura;

    int idUsuario;
    AsignaturaService asignaturaService;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_crear_asignatura);
        idUsuario = getIntent().getIntExtra("idUsuario", -1);
        asignaturaService = new AsignaturaService();
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        idUsuario = getIntent().getIntExtra("idUsuario", -1);
        Toast.makeText(
                this,
                "ID recibido: " + idUsuario,
                Toast.LENGTH_LONG
        ).show();
        etNombreAsig = findViewById(R.id.etNombreAsig);
        etDescripcionAsig = findViewById(R.id.etDescripcionAsig);
        spnTiposAsig = findViewById(R.id.spnTiposAsig);
        btnGuardar_asignatura = findViewById(R.id.btnGuardar_asignatura);
        tvVolverAsignatura=findViewById(R.id.tvVolverAsignatura);



        btnGuardar_asignatura.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                registrarAsignatura();

            }
        });



        tvVolverAsignatura.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();

            }
        });



        Toolbar toolbar=findViewById(R.id.menu_asignatura);
        toolbar.setTitle("ASIGNATURA");
        setSupportActionBar(toolbar);
    }


    private void registrarAsignatura() {

        String nombre = etNombreAsig.getText().toString().trim();

        String descripcion = etDescripcionAsig.getText().toString().trim();

        String tipo = spnTiposAsig.getSelectedItem().toString();

        String error = asignaturaService.validarAsignatura(
                idUsuario,
                nombre,
                descripcion,
                tipo
        );

        if (error != null) {
            Toast.makeText(this, error, Toast.LENGTH_SHORT).show();
            return;
        }
        JSONObject datos = new JSONObject();

        try {
            datos.put("id_usuario", idUsuario);
            datos.put("nombre", nombre);
            datos.put("descripcion", descripcion);
            datos.put("tipo", tipo);

        } catch (Exception e) {
            Toast.makeText(this, "Error al preparar los datos", Toast.LENGTH_SHORT).show();
            return;
        }

        String url = ApiConfig.BASE_URL
                + "asignatura_proyecto&accion=registrar";

        JsonObjectRequest request = new JsonObjectRequest(
                Request.Method.POST,
                url,
                datos,

                response -> {

                    boolean success = response.optBoolean("success");

                    String mensaje = response.optString("message");

                    Toast.makeText(Crear_asignatura.this, mensaje, Toast.LENGTH_SHORT).show();

                    if (success) {
                        finish();
                    }
                },

                errorVolley -> Toast.makeText(Crear_asignatura.this, "Error al registrar: " + errorVolley.getMessage(), Toast.LENGTH_LONG).show()
        );

        VolleySingleton.getInstance(this).agregar(request);
    }








    public boolean onCreateOptionsMenu (Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.menu_asignatura, menu);
        return true;
    }
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        switch (item.getTitle().toString()) {
            case "Volver al Inicio":

                Intent i =new Intent(Crear_asignatura.this,Pantalla_Principal.class);
                i.putExtra("idUsuario", idUsuario);
                startActivity(i);
        }

        return super.onOptionsItemSelected(item);
    }
}