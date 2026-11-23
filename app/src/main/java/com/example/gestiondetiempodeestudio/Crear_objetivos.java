package com.example.gestiondetiempodeestudio;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.ArrayAdapter;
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
import com.example.gestiondetiempodeestudio.model.AsignaturaProyecto;
import com.example.gestiondetiempodeestudio.negocio.ObjetivoService;
import com.example.gestiondetiempodeestudio.network.ApiConfig;
import com.example.gestiondetiempodeestudio.network.VolleySingleton;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class Crear_objetivos extends AppCompatActivity {
    TextView tvVolverObjetivo;
    int idUsuario;
    Spinner spnAsignaturas;
    EditText etNombre_objetivo, etDescripcion_objetivo;
    Button btnGuardar_objetivo;
    ArrayList<AsignaturaProyecto> listaAsignaturas;
    ArrayList<String> nombresAsignaturas;
    ArrayAdapter<String> adapterAsignaturas;
    ObjetivoService objetivoService;
    int idAsignaturaSeleccionada = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_crear_objetivos);
        idUsuario = getIntent().getIntExtra("idUsuario", -1);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        tvVolverObjetivo=findViewById(R.id.tvVolverObjetivo);
        spnAsignaturas = findViewById(R.id.spnAsignaturas);
        etNombre_objetivo = findViewById(R.id.etNombre_objetivo);
        etDescripcion_objetivo = findViewById(R.id.etDescripcion_objetivo);
        btnGuardar_objetivo = findViewById(R.id.btnGuardar_objetivo);
        listaAsignaturas = new ArrayList<>();
        nombresAsignaturas = new ArrayList<>();
        objetivoService = new ObjetivoService();
        //ver en la lista
        listarAsignaturas();
        spnAsignaturas.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, View view, int position, long id) {

                idAsignaturaSeleccionada = listaAsignaturas.get(position).getIdAsignatura();

            }
            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) { idAsignaturaSeleccionada = -1;
            }
        });


        btnGuardar_objetivo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                registrarObjetivo();
            }
        });







//menu
        Toolbar toolbar = findViewById(R.id.menu_objetivos);
        toolbar.setTitle("OBJETIVOS");
        setSupportActionBar(toolbar);


        tvVolverObjetivo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                finish();
            }
        });

    }

//lis asignatura
    private void listarAsignaturas() {

        String url = ApiConfig.BASE_URL
                + "asignatura_proyecto&accion=listar&id_usuario=" + idUsuario;

        JsonObjectRequest request = new JsonObjectRequest(
                Request.Method.GET,
                url,
                null,
                response -> {

                    boolean success = response.optBoolean("success");

                    if (success) { JSONArray datos = response.optJSONArray("data");

                        if (datos != null) {

                            listaAsignaturas.clear();
                            nombresAsignaturas.clear();

                            try {

                                for (int i = 0; i < datos.length(); i++) {
                                    JSONObject objeto = datos.getJSONObject(i);

                                    AsignaturaProyecto asignatura = new AsignaturaProyecto(
                                            objeto.getInt("idUsuario"),
                                            objeto.getInt("idAsignatura"),
                                            objeto.getString("nombre"),
                                            objeto.getString("descripcion"),
                                            objeto.getString("tipo"),
                                            objeto.getString("fechaCreacion")
                                    );

                                    listaAsignaturas.add(asignatura);
                                    nombresAsignaturas.add(asignatura.getNombre());
                                }

                                adapterAsignaturas = new ArrayAdapter<>(
                                        this,
                                        android.R.layout.simple_spinner_item,
                                        nombresAsignaturas
                                );

                                adapterAsignaturas.setDropDownViewResource(
                                        android.R.layout.simple_spinner_dropdown_item
                                );

                                spnAsignaturas.setAdapter(adapterAsignaturas);

                            } catch (JSONException e) {
                                Toast.makeText(this, "Error al procesar las asignaturas",
                                        Toast.LENGTH_SHORT).show();
                            }
                        }

                    } else {
                        Toast.makeText(this, response.optString("message"),
                                Toast.LENGTH_SHORT).show();
                    }
                },
                error -> Toast.makeText(this, "Error al consultar asignaturas",
                        Toast.LENGTH_SHORT).show()
        );

        VolleySingleton.getInstance(this).agregar(request);
    }


    private void registrarObjetivo() {

        String nombre = etNombre_objetivo.getText().toString().trim();
        String descripcion = etDescripcion_objetivo.getText().toString().trim();

        String mensaje = objetivoService.validarObjetivo(
                idUsuario,
                idAsignaturaSeleccionada,
                nombre,
                descripcion
        );

        if (mensaje != null) {
            Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show();
            return;
        }

        JSONObject datos = new JSONObject();

        try {
            datos.put("id_asignatura", idAsignaturaSeleccionada);
            datos.put("id_usuario", idUsuario);
            datos.put("nombre", nombre);
            datos.put("descripcion", descripcion);

        } catch (JSONException e) {
            Toast.makeText(this, "Error al preparar los datos",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        String url = ApiConfig.BASE_URL + "objetivo&accion=registrar";

        JsonObjectRequest request = new JsonObjectRequest(
                Request.Method.POST,
                url,
                datos,
                response -> {

                    boolean success = response.optBoolean("success");

                    Toast.makeText(Crear_objetivos.this, response.optString("message"), Toast.LENGTH_SHORT
                    ).show();

                    if (success) {
                        etNombre_objetivo.setText("");
                        etDescripcion_objetivo.setText("");
                        finish();
                    }
                },
                error -> {
                    Toast.makeText(Crear_objetivos.this, "Error al registrar el objetivo", Toast.LENGTH_SHORT).show();

                    error.printStackTrace();
                }
        );

        VolleySingleton.getInstance(this).agregar(request);


    }











    public boolean onCreateOptionsMenu (Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.menu_objetivos, menu);
        return true;
    }
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {

        switch (item.getTitle().toString()) {
            case "Volver al Inicio":

                Intent i = new Intent(Crear_objetivos.this, Pantalla_Principal.class);
                i.putExtra("idUsuario", idUsuario);
                startActivity(i);
                finish();
                return true;
        }

        return super.onOptionsItemSelected(item);
    }
}