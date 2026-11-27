package com.example.gestiondetiempodeestudio;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.StringRequest;
import com.example.gestiondetiempodeestudio.clase.AsignaturaAdapter;
import com.example.gestiondetiempodeestudio.clase.PlanificacionAdapter;
import com.example.gestiondetiempodeestudio.model.AsignaturaProyecto;
import com.example.gestiondetiempodeestudio.model.SesionPlanificada;
import com.example.gestiondetiempodeestudio.model.SesionPlanificada;
import com.example.gestiondetiempodeestudio.clase.PlanificacionAdapter;
import com.example.gestiondetiempodeestudio.network.ApiConfig;
import com.example.gestiondetiempodeestudio.network.VolleySingleton;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class Planificacion extends AppCompatActivity {
Button btnNueva_planificacion;
    RecyclerView rvPlanificacion;
    ArrayList<SesionPlanificada> listaPlanificacion;
    PlanificacionAdapter adapter;
    int idUsuario;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_planificacion);
        idUsuario = getIntent().getIntExtra("idUsuario", -1);
        Toast.makeText(this, "ID en Planificacion: " + idUsuario, Toast.LENGTH_LONG
        ).show();
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnNueva_planificacion=findViewById(R.id.btnNueva_planificacion);

        btnNueva_planificacion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i =new Intent(Planificacion.this,Crear_planificacion.class);
                i.putExtra("idUsuario", idUsuario);
                startActivity(i);
            }
        });


        Toolbar toolbar = findViewById(R.id.menu_planificacion);
        toolbar.setTitle("PLANIFICACION");
        setSupportActionBar(toolbar);

        rvPlanificacion = findViewById(R.id.rvPlanificacion);
        listaPlanificacion = new ArrayList<>();

        rvPlanificacion.setLayoutManager(new LinearLayoutManager(this));

        adapter = new PlanificacionAdapter(
                listaPlanificacion,

                // ELIMINAR
                sesion -> {
                    eliminarSesion(sesion);
                },

                // EDITAR
                sesion -> {
                    editarSesion(sesion);
                }
        );

        rvPlanificacion.setAdapter(adapter);


        listarSesiones();

    }

    @Override
    protected void onResume() {
        super.onResume();
        listarSesiones();
    }

    private void listarSesiones() {

        String url = ApiConfig.BASE_URL
                + "sesion_planificada&accion=listar&id_usuario=" + idUsuario;

        JsonObjectRequest request = new JsonObjectRequest(
                Request.Method.GET,
                url,
                null,

                response -> {

                    boolean success = response.optBoolean("success");

                    if (success) {

                        JSONArray datos = response.optJSONArray("data");

                        listaPlanificacion.clear();

                        if (datos != null) {

                            try {

                                for (int i = 0; i < datos.length(); i++) {

                                    JSONObject objeto = datos.getJSONObject(i);


                                    SesionPlanificada sesion = new SesionPlanificada(
                                            objeto.getInt("idSesion"),
                                            objeto.getInt("idAsignatura"),
                                            objeto.getString("nombreAsignatura"),
                                            objeto.getString("nombreTarea"),
                                            objeto.getString("fechaProgramada")
                                    );

                                    listaPlanificacion.add(sesion);
                                }

                                adapter.notifyDataSetChanged();

                            } catch (JSONException e) {
                                Log.e("LISTAR_SESIONES", "Error al procesar los datos", e);
                            }
                        }

                    } else {
                        Toast.makeText(Planificacion.this, response.optString("message"), Toast.LENGTH_SHORT).show();
                    }
                },

                error -> {
                    Log.e("LISTAR_SESIONES", "Error de conexión", error);

                    Toast.makeText(Planificacion.this, "Error al consultar las sesiones", Toast.LENGTH_SHORT).show();
                }
        );

        VolleySingleton.getInstance(this).agregar(request);
    }

    //eliminar
    private void eliminarSesion(SesionPlanificada sesion) {

        String url = ApiConfig.BASE_URL
                + "sesion_planificada&accion=eliminar"
                + "&id_sesion=" + sesion.getIdSesion()
                + "&id_usuario=" + idUsuario;

        StringRequest request = new StringRequest(
                Request.Method.DELETE,
                url,

                response -> {
                    try {
                        JSONObject json = new JSONObject(response);

                        String mensaje = json.optString("message");

                        Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show();

                        if (json.optBoolean("success")) {
                            listaPlanificacion.remove(sesion);
                            adapter.notifyDataSetChanged();
                        }

                    } catch (Exception e) {
                        e.printStackTrace();
                        Toast.makeText(this, "Error al procesar la respuesta", Toast.LENGTH_SHORT).show();
                    }
                },

                error -> {
                    Toast.makeText(this, "Error al eliminar la sesión", Toast.LENGTH_SHORT).show();

                    error.printStackTrace();
                }
        );

        VolleySingleton.getInstance(this).agregar(request);
    }

    //enviar datos
    private void editarSesion(SesionPlanificada sesion) {
        Intent i = new Intent(Planificacion.this, Editar_planificacion.class);
        i.putExtra("idUsuario", idUsuario);
        i.putExtra("idSesion", sesion.getIdSesion());
        i.putExtra("idAsignatura", sesion.getIdAsignatura());
        i.putExtra("nombreTarea", sesion.getNombreTarea());
        i.putExtra("fechaProgramada", sesion.getFechaProgramada());
        startActivity(i);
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

                Intent i =new Intent(Planificacion.this,Pantalla_Principal.class);
                i.putExtra("idUsuario", idUsuario);
                startActivity(i);
        }

        return super.onOptionsItemSelected(item);
    }
}