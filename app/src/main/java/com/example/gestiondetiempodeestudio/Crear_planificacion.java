
package com.example.gestiondetiempodeestudio;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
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
import com.example.gestiondetiempodeestudio.negocio.SesionPlanificadaService;
import com.example.gestiondetiempodeestudio.network.ApiConfig;
import com.example.gestiondetiempodeestudio.network.VolleySingleton;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;

public class Crear_planificacion extends AppCompatActivity {

    private TextView tvVolverPlanificacion;
    private TextView txtFechaSesion;
    private EditText txtNombreTarea;
    private Spinner spnAsignatura;
    private Button btnGuardarPlanificacion;

    int idUsuario;
    private SesionPlanificadaService servicio;
    private ArrayList<AsignaturaProyecto> listaAsignaturas = new ArrayList<>();
    private ArrayList<String> nombresAsignaturas = new ArrayList<>();
    private ArrayAdapter<String> adapterAsignaturas;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_crear_planificacion);
        servicio = new SesionPlanificadaService();
        idUsuario = getIntent().getIntExtra("idUsuario", -1);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top,
                    systemBars.right, systemBars.bottom);
            return insets;
        });



        tvVolverPlanificacion = findViewById(R.id.tvVolverPlanificacion);
        txtFechaSesion = findViewById(R.id.txtFechaSesion);
        txtNombreTarea = findViewById(R.id.txtNombreTarea);
        spnAsignatura = findViewById(R.id.spnAsignatura);
        btnGuardarPlanificacion = findViewById(R.id.btnGuardarPlanificacion);
        //mostrar el lista asignat
        adapterAsignaturas = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item, nombresAsignaturas) {
            @Override
            public View getView(int position, View convertView, android.view.ViewGroup parent) {
                TextView texto = (TextView) super.getView(position, convertView, parent);
                texto.setTextColor(getResources().getColor(R.color.azul_oscuro));
                texto.setTextSize(16);
                return texto;
            }
            @Override
            public View getDropDownView(int position, View convertView, android.view.ViewGroup parent) {
                TextView texto = (TextView) super.getDropDownView(position, convertView, parent);
                texto.setTextColor(getResources().getColor(R.color.azul_oscuro));
                texto.setTextSize(16);
                return texto;
            }
        };

        adapterAsignaturas.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spnAsignatura.setAdapter(adapterAsignaturas);

        listarAsignaturas();



        tvVolverPlanificacion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        txtFechaSesion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                mostrarCalendario();
            }
        });

        //regidtr
        btnGuardarPlanificacion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                registrarSesion();
            }
        });

        // menu
        Toolbar toolbar = findViewById(R.id.menu_planificacion);
        toolbar.setTitle("PLANIFICACIÓN");
        setSupportActionBar(toolbar);

    }

    //fecha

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
                    txtFechaSesion.setText(fecha);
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


    //list asig

    private void listarAsignaturas() {

        if (idUsuario <= 0) {
            Toast.makeText(
                    this,
                    "ID del usuario recibido: " + idUsuario,
                    Toast.LENGTH_LONG
            ).show();
            Toast.makeText(this, "Usuario no válido", Toast.LENGTH_SHORT).show();
            return;
        }

        String url = ApiConfig.BASE_URL
                + "asignatura_proyecto&accion=listar&id_usuario=" + idUsuario;

        JsonObjectRequest request = new JsonObjectRequest(
                Request.Method.GET,
                url,
                null,

                response -> {

                    boolean success = response.optBoolean("success");

                    if (success) {

                        JSONArray datos = response.optJSONArray("data");
                        Toast.makeText(
                                Crear_planificacion.this,
                                "Asignaturas recibidas: " + (datos != null ? datos.length() : 0),
                                Toast.LENGTH_LONG
                        ).show();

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

                                adapterAsignaturas.notifyDataSetChanged();

                                if (listaAsignaturas.isEmpty()) {
                                    Toast.makeText(
                                            Crear_planificacion.this,
                                            "Todavía no tienes asignaturas registradas",
                                            Toast.LENGTH_SHORT
                                    ).show();
                                }

                            } catch (JSONException e) {

                                Toast.makeText(
                                        Crear_planificacion.this,
                                        "Error al procesar las asignaturas",
                                        Toast.LENGTH_SHORT
                                ).show();
                            }
                        }

                    } else {

                        Toast.makeText(
                                Crear_planificacion.this,
                                response.optString("message"),
                                Toast.LENGTH_SHORT
                        ).show();
                    }
                },

                error -> Toast.makeText(
                        Crear_planificacion.this,
                        "Error al consultar asignaturas: " + error.getMessage(),
                        Toast.LENGTH_SHORT
                ).show()
        );

        VolleySingleton.getInstance(this).agregar(request);
    }



    //crear asig

    private void registrarSesion() {

        // 1. Obtener los datos del formulario
        String nombreTarea = txtNombreTarea.getText().toString().trim();
        String fechaProgramada = txtFechaSesion.getText().toString().trim();

        // 2. Obtener la asignatura seleccionada
        if (listaAsignaturas.isEmpty() || spnAsignatura.getSelectedItemPosition() < 0) {
            Toast.makeText(this, "No hay asignaturas disponibles", Toast.LENGTH_SHORT).show();
            return;
        }

        int posicion = spnAsignatura.getSelectedItemPosition();

        int idAsignatura = listaAsignaturas.get(posicion).getIdAsignatura();

        // 3. Validar los datos mediante la clase de negocio
        String error = servicio.validarSesionPlanificada(
                idUsuario,
                idAsignatura,
                nombreTarea,
                fechaProgramada
        );

        if (error != null) {
            Toast.makeText(this, error, Toast.LENGTH_SHORT).show();
            return;
        }

        // 4. Preparar los datos para el backend
        JSONObject datos = new JSONObject();

        try {
            datos.put("id_usuario", idUsuario);
            datos.put("id_asignatura", idAsignatura);
            datos.put("nombre_tarea", nombreTarea);
            datos.put("fecha_programada", fechaProgramada + " 00:00:00");

        } catch (JSONException e) {
            Toast.makeText(this, "Error al preparar los datos", Toast.LENGTH_SHORT).show();
            return;
        }

        // 5. Dirección del endpoint
        String url = ApiConfig.BASE_URL
                + "sesion_planificada&accion=registrar";

        // 6. Enviar solicitud POST mediante Volley
        JsonObjectRequest request = new JsonObjectRequest(
                Request.Method.POST,
                url,
                datos,

                response -> {

                    boolean success = response.optBoolean("success");
                    String mensaje = response.optString("message");

                    Toast.makeText(
                            Crear_planificacion.this,
                            mensaje,
                            Toast.LENGTH_SHORT
                    ).show();

                    if (success) {
                        finish();
                    }
                },

                errorVolley -> {

                    Log.e("REGISTRO_SESION", "Error: ", errorVolley);

                    Toast.makeText(
                            Crear_planificacion.this,
                            "Error al registrar la sesión: " + errorVolley.toString(),
                            Toast.LENGTH_LONG
                    ).show();
                }
        );

        VolleySingleton.getInstance(this).agregar(request);
    }


    //menu

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.menu_planificacion, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if ("Volver al Inicio".equals(item.getTitle().toString())) {
            Intent i = new Intent(Crear_planificacion.this, Pantalla_Principal.class);
            i.putExtra("idUsuario", idUsuario);
            startActivity(i);
            finish();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}
