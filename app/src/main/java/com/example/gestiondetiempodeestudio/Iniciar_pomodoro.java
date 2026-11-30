package com.example.gestiondetiempodeestudio;

import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.Request;
import com.android.volley.toolbox.JsonObjectRequest;
import com.example.gestiondetiempodeestudio.model.ConfiguracionPomodoro;
import com.example.gestiondetiempodeestudio.model.SesionPlanificada;
import com.example.gestiondetiempodeestudio.network.ApiConfig;
import com.example.gestiondetiempodeestudio.network.VolleySingleton;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Locale;

public class Iniciar_pomodoro extends AppCompatActivity {
    TextView tvVolverInico_pomodoro,tvNumero_temporizador,tvFasePomodoro;
    private int idUsuario;
    Button btnIniciar_pomodoro,btnPausar_pomodoro,btnReiniciar_pomodoro,btnFinalizae_pomodoro;

    private Spinner spnSeleccionar_planificacion;
    private TextView tvDetalles_planificacion;
    private ArrayList<SesionPlanificada> listaSesiones;
    private ArrayList<String> nombresSesiones;
    private ArrayAdapter<String> adapterSesiones;

    private Spinner spnConfiguracionPomodoro;
    private TextView tvDetalleConfiguracion;
    private ArrayList<ConfiguracionPomodoro> listaConfiguraciones;
    private ArrayList<String> nombresConfiguraciones;
    private ArrayAdapter<String> adapterConfiguraciones;


    private CountDownTimer temporizador;
    private long tiempoRestanteMilisegundos;
    private boolean temporizadorActivo = false;
    private boolean temporizadorIniciado = false;

    private int idInicioPomodoro = -1;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_iniciar_pomodoro);
        idUsuario = getIntent().getIntExtra("idUsuario", -1);
        tvNumero_temporizador = findViewById(R.id.tvNumero_temporizador);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        listaSesiones = new ArrayList<>();
        nombresSesiones = new ArrayList<>();

        tvVolverInico_pomodoro=findViewById(R.id.tvVolverInico_pomodoro);
        spnSeleccionar_planificacion = findViewById(R.id.spnSeleccionar_planificacion);
        tvDetalles_planificacion = findViewById(R.id.tvDetalles_planificacion);
        adapterSesiones = new ArrayAdapter<>(this, R.layout.spinner_item, nombresSesiones);
        adapterSesiones.setDropDownViewResource(R.layout.spinner_item);
        spnSeleccionar_planificacion.setAdapter(adapterSesiones);
        tvFasePomodoro = findViewById(R.id.tvFasePomodoro);
        btnIniciar_pomodoro=findViewById(R.id.btnIniciar_pomodoro);
        btnPausar_pomodoro = findViewById(R.id.btnPausar_pomodoro);
        btnReiniciar_pomodoro = findViewById(R.id.btnReiniciar_pomodoro);
        btnFinalizae_pomodoro = findViewById(R.id. btnFinalizae_pomodoro);

        listarSesiones();
        spnSeleccionar_planificacion.setOnItemSelectedListener(
                new AdapterView.OnItemSelectedListener() {

                    @Override
                    public void onItemSelected(
                            AdapterView<?> parent,
                            android.view.View view,
                            int position,
                            long id) {

                        if (!listaSesiones.isEmpty()) {

                            SesionPlanificada sesionSeleccionada =
                                    listaSesiones.get(position);

                            int idAsignatura =
                                    sesionSeleccionada.getIdAsignatura();

                            listarObjetivos(idAsignatura);
                        }
                    }

                    @Override
                    public void onNothingSelected(AdapterView<?> parent) {

                        tvDetalles_planificacion.setText("Selecciona una sesión planificada");
                    }
                }
        );

        spnConfiguracionPomodoro = findViewById(R.id.spnConfiguracionPomodoro);
        tvDetalleConfiguracion = findViewById(R.id.tvDetalleConfiguracion);
        listaConfiguraciones = new ArrayList<>();
        nombresConfiguraciones = new ArrayList<>();
        adapterConfiguraciones = new ArrayAdapter<>(this, R.layout.spinner_item, nombresConfiguraciones);
        adapterConfiguraciones.setDropDownViewResource(R.layout.spinner_item);
        spnConfiguracionPomodoro.setAdapter(adapterConfiguraciones);
        listarConfiguraciones();

        spnConfiguracionPomodoro.setOnItemSelectedListener(
                new AdapterView.OnItemSelectedListener() {

                    @Override
                    public void onItemSelected(
                            AdapterView<?> parent,
                            android.view.View view,
                            int position,
                            long id) {

                        if (!listaConfiguraciones.isEmpty()) {

                            ConfiguracionPomodoro configuracion =
                                    listaConfiguraciones.get(position);

                            tvDetalleConfiguracion.setText(
                                    "Estudio: " + configuracion.getTiempoEstudio() + " min" +
                                            "\nDescanso corto: " + configuracion.getDescansoCorto() + " min" +
                                            "\nDescanso largo: " + configuracion.getDescansoLargo() + " min" +
                                            "\nIntervalo de descanso largo: " +
                                            configuracion.getIntervaloDescansoLargo()
                            );
                        }
                    }

                    @Override
                    public void onNothingSelected(AdapterView<?> parent) {
                        tvDetalleConfiguracion.setText("Seleccione una configuración");
                    }
                }
        );



        tvVolverInico_pomodoro.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
               finish();
            }
        });

        btnIniciar_pomodoro.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!temporizadorIniciado) {
                    registrarInicioPomodoro();
                }
            }
        });
        btnPausar_pomodoro.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (temporizadorActivo && temporizador != null) {

                    temporizador.cancel();
                    temporizadorActivo = false;

                    Toast.makeText(Iniciar_pomodoro.this, "Temporizador pausado", Toast.LENGTH_SHORT).show();
                }
            }
        });
        btnReiniciar_pomodoro.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!temporizadorActivo && temporizadorIniciado
                        && tiempoRestanteMilisegundos > 0) {

                    iniciarTemporizador(tiempoRestanteMilisegundos);

                    Toast.makeText(Iniciar_pomodoro.this,
                            "Temporizador reanudado",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });
        btnFinalizae_pomodoro.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finalizarPomodoro();
            }
        });



    }

    //lista asignat
    private void listarSesiones() {

        String url = ApiConfig.BASE_URL
                + "sesion_planificada&accion=listar&id_usuario="
                + idUsuario;

        JsonObjectRequest request = new JsonObjectRequest(
                Request.Method.GET,
                url,
                null,

                response -> {

                    if (response.optBoolean("success")) {

                        JSONArray datos = response.optJSONArray("data");

                        listaSesiones.clear();
                        nombresSesiones.clear();

                        if (datos != null) {

                            try {

                                for (int i = 0; i < datos.length(); i++) {

                                    JSONObject objeto = datos.getJSONObject(i);

                                    SesionPlanificada sesion =
                                            new SesionPlanificada(
                                                    objeto.getInt("idSesion"),
                                                    objeto.getInt("idAsignatura"),
                                                    objeto.getString("nombreAsignatura"),
                                                    objeto.getString("nombreTarea"),
                                                    objeto.getString("fechaProgramada")
                                            );

                                    listaSesiones.add(sesion);

                                    // El Spinner muestra el nombre de la tarea
                                    nombresSesiones.add(
                                            sesion.getNombreTarea()
                                    );
                                }

                                adapterSesiones.notifyDataSetChanged();

                                if (!listaSesiones.isEmpty()) {
                                    tvDetalles_planificacion.setText("Selecciona una sesión planificada");
                                } else {
                                    tvDetalles_planificacion.setText("No tienes sesiones planificadas");
                                }

                            } catch (Exception e) {

                                Log.e(
                                        "INICIAR_POMODORO",
                                        "Error al procesar sesiones",
                                        e
                                );
                            }

                        }

                    } else {

                        Toast.makeText(
                                this,
                                response.optString("message"),
                                Toast.LENGTH_SHORT
                        ).show();
                    }
                },

                error -> {

                    Log.e(
                            "INICIAR_POMODORO",
                            "Error al consultar sesiones",
                            error
                    );

                    Toast.makeText(
                            this,
                            "Error al consultar las sesiones planificadas",
                            Toast.LENGTH_SHORT
                    ).show();
                }
        );

        VolleySingleton.getInstance(this).agregar(request);
    }

    //lista objeti
    private void listarObjetivos(int idAsignatura) {

        String url = ApiConfig.BASE_URL
                + "objetivo&accion=listar&id_usuario="
                + idUsuario;

        JsonObjectRequest request = new JsonObjectRequest(
                Request.Method.GET,
                url,
                null,

                response -> {

                    if (response.optBoolean("success")) {

                        JSONArray datos = response.optJSONArray("data");

                        boolean encontrado = false;

                        if (datos != null) {

                            for (int i = 0; i < datos.length(); i++) {

                                JSONObject objeto = datos.optJSONObject(i);

                                if (objeto != null &&
                                        objeto.optInt("idAsignatura") == idAsignatura) {

                                    String nombreAsignatura =
                                            objeto.optString("nombreAsignatura");

                                    String nombreObjetivo =
                                            objeto.optString("nombre");

                                    String descripcion =
                                            objeto.optString("descripcion");

                                    tvDetalles_planificacion.setText(
                                            "Asignatura: " + nombreAsignatura +
                                                    "\n\nObjetivo: " + nombreObjetivo +
                                                    "\n\nDescripción: " + descripcion
                                    );

                                    encontrado = true;
                                    break;
                                }
                            }
                        }

                        if (!encontrado) {
                            tvDetalles_planificacion.setText(
                                    "Asignatura: " +
                                            listaSesiones.get(
                                                    spnSeleccionar_planificacion.getSelectedItemPosition()
                                            ).getNombreAsignatura() +
                                            "\n\nNo hay objetivos registrados para esta asignatura."
                            );
                        }

                    } else {

                        Toast.makeText(this, response.optString("message"), Toast.LENGTH_SHORT).show();
                    }
                },

                error -> {

                    Log.e(
                            "OBJETIVOS",
                            "Error al consultar objetivos",
                            error
                    );

                    Toast.makeText(this, "Error al consultar los objetivos", Toast.LENGTH_SHORT).show();
                }
        );

        VolleySingleton.getInstance(this).agregar(request);
    }

    //listar configuracion pomodorp
    private void listarConfiguraciones() {

        String url = ApiConfig.BASE_URL
                + "inicio_pomodoro&accion=listar_configuraciones&id_usuario="
                + idUsuario;

        JsonObjectRequest request = new JsonObjectRequest(
                Request.Method.GET,
                url,
                null,

                response -> {

                    if (response.optBoolean("success")) {

                        JSONArray datos = response.optJSONArray("data");

                        listaConfiguraciones.clear();
                        nombresConfiguraciones.clear();

                        if (datos != null) {

                            try {

                                for (int i = 0; i < datos.length(); i++) {

                                    JSONObject objeto = datos.getJSONObject(i);

                                    ConfiguracionPomodoro configuracion =
                                            new ConfiguracionPomodoro(
                                                    objeto.getInt("idPomodoro"),
                                                    idUsuario,
                                                    objeto.getString("nombreConfiguracion"),
                                                    objeto.getInt("tiempoEstudio"),
                                                    objeto.getInt("descansoCorto"),
                                                    objeto.getInt("descansoLargo"),
                                                    objeto.getInt("intervaloDescansoLargo")
                                            );

                                    listaConfiguraciones.add(configuracion);

                                    nombresConfiguraciones.add(
                                            configuracion.getNombreConfiguracion()
                                    );
                                }

                                adapterConfiguraciones.notifyDataSetChanged();

                            } catch (Exception e) {

                                Log.e(
                                        "CONFIGURACIONES",
                                        "Error al procesar configuraciones",
                                        e
                                );
                            }
                        }

                    } else {

                        Toast.makeText(
                                this,
                                response.optString("message"),
                                Toast.LENGTH_SHORT
                        ).show();
                    }
                },

                error -> {

                    Log.e("CONFIGURACIONES", "Error de conexión", error);

                    Toast.makeText(this, "Error al consultar las configuraciones", Toast.LENGTH_SHORT).show();
                }
        );

        VolleySingleton.getInstance(this).agregar(request);
    }

    //inicio pomodoro
    private void iniciarTemporizador(long tiempo) {

        temporizador = new CountDownTimer(tiempo, 1000) {

            @Override
            public void onTick(long millisUntilFinished) {
                tiempoRestanteMilisegundos = millisUntilFinished;

                int minutos = (int) (millisUntilFinished / 1000) / 60;
                int segundos = (int) (millisUntilFinished / 1000) % 60;

                String tiempo = String.format(
                        Locale.getDefault(),
                        "%02d:%02d",
                        minutos,
                        segundos
                );

                tvNumero_temporizador.setText(tiempo);
            }

            @Override
            public void onFinish() {
                tiempoRestanteMilisegundos = 0;
                temporizadorActivo = false;

                tvNumero_temporizador.setText("00:00");

            }
        }.start();

        temporizadorActivo = true;
    }

    private void iniciarEstudio() {

        if (listaConfiguraciones.isEmpty()) {
            Toast.makeText(this, "No hay configuraciones disponibles", Toast.LENGTH_SHORT).show();
            return;
        }

        int posicion = spnConfiguracionPomodoro.getSelectedItemPosition();

        ConfiguracionPomodoro configuracion = listaConfiguraciones.get(posicion);
        tiempoRestanteMilisegundos = configuracion.getTiempoEstudio() * 60 * 1000L;
        tvFasePomodoro.setText("ESTUDIO");
        iniciarTemporizador(tiempoRestanteMilisegundos);

        temporizadorIniciado = true;
    }


    private void registrarInicioPomodoro() {

        if (listaSesiones.isEmpty() || listaConfiguraciones.isEmpty()) {
            Toast.makeText(this, "Selecciona una sesión y una configuración",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        int posicionSesion = spnSeleccionar_planificacion.getSelectedItemPosition();
        int posicionConfiguracion = spnConfiguracionPomodoro.getSelectedItemPosition();

        SesionPlanificada sesion = listaSesiones.get(posicionSesion);
        ConfiguracionPomodoro configuracion = listaConfiguraciones.get(posicionConfiguracion);

        String url = ApiConfig.BASE_URL + "inicio_pomodoro&accion=registrar_inicio";

        JSONObject parametros = new JSONObject();

        try {
            parametros.put("id_sesion", sesion.getIdSesion());
            parametros.put("id_pomodoro", configuracion.getIdConfiguracion());
            parametros.put("id_usuario", idUsuario);

        } catch (JSONException e) {
            e.printStackTrace();
            return;
        }

        JsonObjectRequest request = new JsonObjectRequest(
                Request.Method.POST,
                url,
                parametros,

                response -> {
                    try {
                        boolean success = response.getBoolean("success");

                        if (success) {

                            JSONObject datos = response.optJSONObject("data");

                            if (datos != null) {
                                idInicioPomodoro = datos.optInt("idInicioPomodoro", -1);
                            } else {
                                idInicioPomodoro = response.optInt("idInicioPomodoro", -1);
                            }

                            if (idInicioPomodoro != -1) {
                                iniciarEstudio();
                            } else {
                                Toast.makeText(this,
                                        "No se recibió el identificador de la sesión",
                                        Toast.LENGTH_LONG).show();
                            }

                        } else {
                            Toast.makeText(this,
                                    response.optString("message", "No se pudo registrar el inicio"),
                                    Toast.LENGTH_LONG).show();
                        }

                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                },

                error -> {
                    Toast.makeText(this,
                            "Error al registrar el inicio de Pomodoro",
                            Toast.LENGTH_LONG).show();
                    Log.e("POMODORO", "Error: " + error.toString());
                }
        );

        VolleySingleton.getInstance(this).agregar(request);
    }


    private void finalizarPomodoro() {

        if (idInicioPomodoro == -1) {
            Toast.makeText(Iniciar_pomodoro.this, "Primero debes iniciar una sesión", Toast.LENGTH_SHORT).show();
            return;
        }

        btnFinalizae_pomodoro.setEnabled(false);

        if (temporizador != null) {
            temporizador.cancel();
        }

        temporizadorActivo = false;

        String url = ApiConfig.BASE_URL + "inicio_pomodoro&accion=finalizar";

        JSONObject parametros = new JSONObject();

        try {
            parametros.put("id_inicio_pomodoro", idInicioPomodoro);
            parametros.put("id_usuario", idUsuario);

        } catch (JSONException e) {
            e.printStackTrace();
            btnFinalizae_pomodoro.setEnabled(true);
            return;
        }

        JsonObjectRequest request = new JsonObjectRequest(
                Request.Method.PUT,
                url,
                parametros,

                response -> {

                    boolean success = response.optBoolean("success", false);

                    if (success) {

                        temporizadorIniciado = false;
                        idInicioPomodoro = -1;

                        tvFasePomodoro.setText("FINALIZADO");
                        tvNumero_temporizador.setText("00:00");

                        Toast.makeText(Iniciar_pomodoro.this, "Sesión finalizada correctamente", Toast.LENGTH_LONG).show();

                    } else {

                        btnFinalizae_pomodoro.setEnabled(true);

                        Toast.makeText(Iniciar_pomodoro.this, response.optString("message", "No se pudo finalizar la sesión"), Toast.LENGTH_LONG).show();
                    }
                },

                error -> {

                    btnFinalizae_pomodoro.setEnabled(true);

                    Toast.makeText(Iniciar_pomodoro.this, "Error al finalizar la sesión", Toast.LENGTH_LONG).show();

                    Log.e("POMODORO_FINALIZAR",
                            "Error: " + error.toString());
                }
        );

        VolleySingleton.getInstance(this).agregar(request);
    }
}