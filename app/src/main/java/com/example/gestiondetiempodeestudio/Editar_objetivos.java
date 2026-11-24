package com.example.gestiondetiempodeestudio;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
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
import com.example.gestiondetiempodeestudio.network.ApiConfig;
import com.example.gestiondetiempodeestudio.network.VolleySingleton;

import org.json.JSONException;
import org.json.JSONObject;

public class Editar_objetivos extends AppCompatActivity {
    TextView tvEditObjetVolverObjetivo;
    Button btnEditObjetGuardar_objetivo;
    EditText etEditObjetDescripcion_objetivo,etEditObjetNombre_objetivo;
    Spinner spnAsignaturas;

    int idUsuario;
    int idAsignatura;
    int idObjetivo;
    String nombreObjetivo;
    String descripcionObjetivo;
    String nombreAsignatura;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_editar_objetivos);
        idUsuario = getIntent().getIntExtra("idUsuario", -1);
        idAsignatura = getIntent().getIntExtra("idAsignatura", -1);
        idObjetivo = getIntent().getIntExtra("idObjetivo", -1);
        nombreObjetivo = getIntent().getStringExtra("nombre");
        descripcionObjetivo = getIntent().getStringExtra("descripcion");
        nombreAsignatura = getIntent().getStringExtra("nombreAsignatura");
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tvEditObjetVolverObjetivo=findViewById(R.id.tvEditObjetVolverObjetivo);
        btnEditObjetGuardar_objetivo=findViewById(R.id.btnEditObjetGuardar_objetivo);
        etEditObjetNombre_objetivo = findViewById(R.id.etEditObjetNombre_objetivo);
        etEditObjetDescripcion_objetivo = findViewById(R.id.etEditObjetDescripcion_objetivo);
        spnAsignaturas = findViewById(R.id.spnAsignaturas);

        etEditObjetNombre_objetivo.setText(nombreObjetivo);
        etEditObjetDescripcion_objetivo.setText(descripcionObjetivo);



   //menu
        //menu
        Toolbar toolbar=findViewById(R.id.menu_objetivos);
        toolbar.setTitle("OBJETIVOS");
        setSupportActionBar(toolbar);


        btnEditObjetGuardar_objetivo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                actualizarObjetivo();
            }
        });
      tvEditObjetVolverObjetivo.setOnClickListener(new View.OnClickListener() {
          @Override
          public void onClick(View v) {
              Intent i =new Intent(Editar_objetivos.this,Objective.class);
              i.putExtra("idUsuario", idUsuario);
              startActivity(i);


          }
      });

    }

    //editarr
    private void actualizarObjetivo() {

        String nombre = etEditObjetNombre_objetivo.getText().toString().trim();
        String descripcion = etEditObjetDescripcion_objetivo.getText().toString().trim();

        if (nombre.isEmpty()) {
            etEditObjetNombre_objetivo.setError("Ingrese el nombre del objetivo");
            etEditObjetNombre_objetivo.requestFocus();
            return;
        }

        if (nombre.length() > 150) {
            etEditObjetNombre_objetivo.setError("Máximo 150 caracteres");
            etEditObjetNombre_objetivo.requestFocus();
            return;
        }

        JSONObject datos = new JSONObject();

        Log.d("DATOS_ACTUALIZAR", datos.toString());

        Log.d("ID_OBJETIVO", String.valueOf(idObjetivo));
        Log.d("ID_USUARIO", String.valueOf(idUsuario));
        Log.d("NOMBRE", nombre);

        try {
            datos.put("id_objetivo", idObjetivo);
            datos.put("id_usuario", idUsuario);
            datos.put("nombre", nombre);
            datos.put("descripcion", descripcion);

        } catch (JSONException e) {
            e.printStackTrace();
            return;
        }

        // URL de actualización
        String url = ApiConfig.BASE_URL
                + "objetivo&accion=actualizar";

        JsonObjectRequest request = new JsonObjectRequest(
                Request.Method.PUT,
                url,
                datos,
                response -> {

                    if (response.optBoolean("success")) {

                        Toast.makeText(
                                this,
                                "Objetivo actualizado correctamente",
                                Toast.LENGTH_SHORT
                        ).show();

                        finish();

                    } else {

                        Toast.makeText(
                                this,
                                response.optString("message"),
                                Toast.LENGTH_LONG
                        ).show();
                    }
                },
                error -> {

                    String mensaje = "Error al actualizar";

                    if (error.networkResponse != null
                            && error.networkResponse.data != null) {

                        try {
                            String respuesta = new String(
                                    error.networkResponse.data,
                                    java.nio.charset.StandardCharsets.UTF_8
                            );

                            JSONObject resultado = new JSONObject(respuesta);
                            mensaje = resultado.optString("message", mensaje);

                        } catch (JSONException e) {
                            Log.e("ERROR_JSON_EDITAR", e.toString());
                        }
                    }

                    Log.e("ERROR_ACTUALIZAR", mensaje);

                    Toast.makeText(
                            this,
                            mensaje,
                            Toast.LENGTH_LONG
                    ).show();
                }
        );

        VolleySingleton.getInstance(this).agregar(request);
    }

    //menu
    public boolean onCreateOptionsMenu (Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.menu_objetivos, menu);
        return true;
    }
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        switch (item.getTitle().toString()) {
            case "Volver al Inicio":

                Intent i =new Intent(Editar_objetivos.this,Pantalla_Principal.class);
                i.putExtra("idUsuario", idUsuario);
                startActivity(i);
        }

        return super.onOptionsItemSelected(item);
    }

}