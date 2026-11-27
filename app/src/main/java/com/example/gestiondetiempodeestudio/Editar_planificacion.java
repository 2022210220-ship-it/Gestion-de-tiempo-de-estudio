package com.example.gestiondetiempodeestudio;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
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
import com.example.gestiondetiempodeestudio.negocio.SesionPlanificadaService;
import com.example.gestiondetiempodeestudio.network.ApiConfig;
import com.example.gestiondetiempodeestudio.network.VolleySingleton;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;

public class Editar_planificacion extends AppCompatActivity {
    Button btnGuardarPlanificacionEditar;
    TextView tvVolverPlanificacionEditar,txtFechaSesionEditPlani;
    int idUsuario;

    private int idSesion;
    private int idAsignatura;
    private String nombreTarea;
    private String fechaProgramada;
    private Spinner spnAsignaturaEditar;
    private EditText txtNombreTareaEditPlani;
    private ArrayList<String> nombresAsignaturas = new ArrayList<>();
    private ArrayList<Integer> idsAsignaturas = new ArrayList<>();
    private SesionPlanificadaService servicio = new SesionPlanificadaService();


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_editar_planificacion);
        idUsuario = getIntent().getIntExtra("idUsuario", -1);
        idSesion = getIntent().getIntExtra("idSesion", -1);
        idAsignatura = getIntent().getIntExtra("idAsignatura", -1);
        nombreTarea = getIntent().getStringExtra("nombreTarea");
        fechaProgramada = getIntent().getStringExtra("fechaProgramada");

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnGuardarPlanificacionEditar=findViewById(R.id.btnGuardarPlanificacionEditar);
        tvVolverPlanificacionEditar=findViewById(R.id.tvVolverPlanificacionEditar);
        spnAsignaturaEditar = findViewById(R.id.spnAsignaturaEditar);
        txtNombreTareaEditPlani = findViewById(R.id.txtNombreTareaEditPlani);
        txtFechaSesionEditPlani = findViewById(R.id.txtFechaSesionEditPlani);
        cargarAsignaturas();

        txtNombreTareaEditPlani.setText(nombreTarea);
        if (fechaProgramada != null && fechaProgramada.length() >= 10) {
            txtFechaSesionEditPlani.setText(fechaProgramada.substring(0, 10));
        }

        txtFechaSesionEditPlani.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mostrarCalendario();
            }
        });

        btnGuardarPlanificacionEditar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                actualizarSesion();
            }
        });


       //menu
        Toolbar toolbar = findViewById(R.id.menu_planificacion);
        toolbar.setTitle("PLANIFICACION");
        setSupportActionBar(toolbar);

        tvVolverPlanificacionEditar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
 //carga asig
    private void cargarAsignaturas() {

        String url = ApiConfig.BASE_URL
                + "asignatura_proyecto&accion=listar&id_usuario=" + idUsuario;

        JsonObjectRequest request = new JsonObjectRequest(
                Request.Method.GET,
                url,
                null,
                response -> {
                    try {
                        boolean success = response.getBoolean("success");

                        if (success) {
                            JSONArray datos = response.getJSONArray("data");

                            nombresAsignaturas.clear();
                            idsAsignaturas.clear();

                            for (int i = 0; i < datos.length(); i++) {

                                JSONObject asignatura = datos.getJSONObject(i);

                                int id = asignatura.getInt("idAsignatura");
                                String nombre = asignatura.getString("nombre");

                                idsAsignaturas.add(id);
                                nombresAsignaturas.add(nombre);
                            }

                            ArrayAdapter<String> adapter = new ArrayAdapter<String>(
                                    this,
                                    android.R.layout.simple_spinner_item,
                                    nombresAsignaturas
                            ) {
                                @Override
                                public View getView(int position, View convertView, ViewGroup parent) {
                                    TextView texto = (TextView) super.getView(position, convertView, parent);
                                    texto.setTextColor(Color.rgb(35, 55, 95));
                                    return texto;
                                }

                                @Override
                                public View getDropDownView(int position, View convertView, ViewGroup parent) {
                                    TextView texto = (TextView) super.getDropDownView(position, convertView, parent);
                                    texto.setTextColor(Color.rgb(35, 55, 95));
                                    return texto;
                                }
                            };

                            adapter.setDropDownViewResource(
                                    android.R.layout.simple_spinner_dropdown_item
                            );

                            spnAsignaturaEditar.setAdapter(adapter);

                            // Seleccionar la asignatura actual
                            for (int i = 0; i < idsAsignaturas.size(); i++) {

                                if (idsAsignaturas.get(i) == idAsignatura) {
                                    spnAsignaturaEditar.setSelection(i);
                                    break;
                                }
                            }
                        }

                    } catch (Exception e) {
                        Toast.makeText(this,
                                "Error al procesar las asignaturas",
                                Toast.LENGTH_SHORT).show();
                    }
                },
                error -> Toast.makeText(this,
                        "Error al cargar las asignaturas",
                        Toast.LENGTH_SHORT).show()
        );

        VolleySingleton.getInstance(this).agregar(request);
    }

    //mostrar calendari
    private void mostrarCalendario() {

        Calendar calendario = Calendar.getInstance();

        int anio = calendario.get(Calendar.YEAR);
        int mes = calendario.get(Calendar.MONTH);
        int dia = calendario.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(
                this,
                R.style.DatePickerDialogTheme,
                (view, year, month, dayOfMonth) -> {

                    String fecha = String.format(
                            Locale.getDefault(),
                            "%04d-%02d-%02d",
                            year,
                            month + 1,
                            dayOfMonth
                    );

                    txtFechaSesionEditPlani.setText(fecha);
                },
                anio,
                mes,
                dia
        );

        datePickerDialog.getDatePicker().setMinDate(
                System.currentTimeMillis() - 1000
        );

        datePickerDialog.show();

        datePickerDialog.getButton(DatePickerDialog.BUTTON_POSITIVE)
                .setTextColor(getResources().getColor(R.color.azul_oscuro));

        datePickerDialog.getButton(DatePickerDialog.BUTTON_NEGATIVE)
                .setTextColor(getResources().getColor(R.color.azul_oscuro));
    }

    //guardar'

    private void actualizarSesion() {


        String nombreTarea = txtNombreTareaEditPlani.getText().toString().trim();
        String fechaProgramada = txtFechaSesionEditPlani.getText().toString().trim();


        if (idsAsignaturas.isEmpty() || spnAsignaturaEditar.getSelectedItemPosition() < 0) {
            Toast.makeText(this, "No hay asignaturas disponibles", Toast.LENGTH_SHORT).show();
            return;
        }

        int posicion = spnAsignaturaEditar.getSelectedItemPosition();
        int nuevaIdAsignatura = idsAsignaturas.get(posicion);


        String error = servicio.validarSesionPlanificada(
                idUsuario,
                nuevaIdAsignatura,
                nombreTarea,
                fechaProgramada
        );

        if (error != null) {
            Toast.makeText(this, error, Toast.LENGTH_SHORT).show();
            return;
        }


        JSONObject datos = new JSONObject();

        try {
            datos.put("id_sesion", idSesion);
            datos.put("id_usuario", idUsuario);
            datos.put("id_asignatura", nuevaIdAsignatura);
            datos.put("nombre_tarea", nombreTarea);
            datos.put("fecha_programada", fechaProgramada + " 00:00:00");

        } catch (JSONException e) {
            Toast.makeText(this, "Error al preparar los datos", Toast.LENGTH_SHORT).show();
            return;
        }

        String url = ApiConfig.BASE_URL
                + "sesion_planificada&accion=actualizar";

        JsonObjectRequest request = new JsonObjectRequest(
                Request.Method.PUT,
                url,
                datos,

                response -> {

                    boolean success = response.optBoolean("success");
                    String mensaje = response.optString("message");

                    Toast.makeText(
                            Editar_planificacion.this,
                            mensaje,
                            Toast.LENGTH_SHORT
                    ).show();

                    if (success) {
                        finish();
                    }
                },

                errorVolley -> {

                    Log.e("ACTUALIZAR_SESION", "Error: ", errorVolley);

                    Toast.makeText(
                            Editar_planificacion.this,
                            "Error al actualizar la sesión: " + errorVolley.toString(),
                            Toast.LENGTH_LONG
                    ).show();
                }
        );

        VolleySingleton.getInstance(this).agregar(request);
    }



    //menu
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.menu_planificacion, menu);
        return true;
    }

    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        switch (item.getTitle().toString()) {
            case "Volver al Inicio":

                Intent i =new Intent(Editar_planificacion.this,Pantalla_Principal.class);
                i.putExtra("idUsuario", idUsuario);
                startActivity(i);
        }

        return super.onOptionsItemSelected(item);
    }
}