package com.example.gestiondetiempodeestudio;

import android.content.Intent;
import android.os.Bundle;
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
import com.example.gestiondetiempodeestudio.clase.PomodoroAdapter;
import com.example.gestiondetiempodeestudio.model.ConfiguracionPomodoro;
import com.example.gestiondetiempodeestudio.network.ApiConfig;
import com.example.gestiondetiempodeestudio.network.VolleySingleton;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class Pomodoro extends AppCompatActivity {
    int idUsuario;
    Button btnNuevaConfiguracion;
    RecyclerView rvPomodoro;
    PomodoroAdapter adapter;
    List<ConfiguracionPomodoro> listaConfiguraciones;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_pomodoro);
        idUsuario = getIntent().getIntExtra("idUsuario", -1);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

  //recicleViu
        btnNuevaConfiguracion=findViewById(R.id.btnNuevaConfiguracion);
        rvPomodoro = findViewById(R.id.rvPomodoro);
        listaConfiguraciones = new ArrayList<>();

        adapter = new PomodoroAdapter(listaConfiguraciones,
                new PomodoroAdapter.OnItemClickListener() {
                    @Override
                    public void onEditar(ConfiguracionPomodoro configuracion) {
                        Intent intent = new Intent(Pomodoro.this, Editar_configuracionPomodoro.class);
                        intent.putExtra("idPomodoro", configuracion.getIdConfiguracion());
                        intent.putExtra("idUsuario", configuracion.getIdUsuario());
                        intent.putExtra("nombreConfiguracion", configuracion.getNombreConfiguracion());
                        intent.putExtra("tiempoEstudio", configuracion.getTiempoEstudio());
                        intent.putExtra("descansoCorto", configuracion.getDescansoCorto());
                        intent.putExtra("descansoLargo", configuracion.getDescansoLargo());
                        intent.putExtra("intervaloDescansoLargo", configuracion.getIntervaloDescansoLargo());

                        startActivity(intent);
                    }
                    @Override
                    public void onEliminar(ConfiguracionPomodoro configuracion) {
                        eliminarConfiguracion(configuracion);
                    }
                });

        rvPomodoro.setLayoutManager(new LinearLayoutManager(this));
        rvPomodoro.setAdapter(adapter);


        //menu
        Toolbar toolbar=findViewById(R.id.menu_pomodoro);
        toolbar.setTitle("CONFIG POMODORO");
        setSupportActionBar(toolbar);



        btnNuevaConfiguracion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(Pomodoro.this, Configuracion_Pomodoro.class);
                i.putExtra("idUsuario", idUsuario);
                startActivity(i);

            }
        });
    }

    protected void onResume() {
        super.onResume();cargarConfiguraciones();
    }





    public boolean onCreateOptionsMenu (Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.menu_pomodoro, menu);
        return true;
    }

    public boolean onOptionsItemSelected(@NonNull MenuItem item) {

        switch (item.getTitle().toString()) {
            case "Volver al Inicio":

                Intent i = new Intent(Pomodoro.this, Pantalla_Principal.class);
                i.putExtra("idUsuario", idUsuario);
                startActivity(i);
                finish();
                return true;
        }

        return super.onOptionsItemSelected(item);
    }

//lista
    private void cargarConfiguraciones() {

        String url = ApiConfig.BASE_URL
                + "configuracionpomodoro&accion=listar&id_usuario=" + idUsuario;

        JsonObjectRequest request = new JsonObjectRequest(
                Request.Method.GET,
                url,
                null,
                response -> {
                    try {
                        boolean success = response.getBoolean("success");

                        if (success) {
                            JSONArray datos = response.getJSONArray("data");

                            listaConfiguraciones.clear();

                            for (int i = 0; i < datos.length(); i++) {

                                JSONObject objeto = datos.getJSONObject(i);

                                ConfiguracionPomodoro configuracion =
                                        new ConfiguracionPomodoro(
                                                objeto.getInt("idPomodoro"),
                                                objeto.getInt("idUsuario"),
                                                objeto.getString("nombreConfiguracion"),
                                                objeto.getInt("tiempoEstudio"),
                                                objeto.getInt("descansoCorto"),
                                                objeto.getInt("descansoLargo"),
                                                objeto.getInt("intervaloDescansoLargo")
                                        );

                                listaConfiguraciones.add(configuracion);
                            }

                            adapter.notifyDataSetChanged();

                        } else {
                            Toast.makeText(this, response.getString("message"), Toast.LENGTH_SHORT).show();
                        }

                    } catch (Exception e) {
                        Toast.makeText(this, "Error al procesar las configuraciones", Toast.LENGTH_SHORT).show();
                    }
                },
                error -> Toast.makeText(this, "Error al conectar con el servidor", Toast.LENGTH_SHORT).show()
        );

        VolleySingleton.getInstance(this).agregar(request);
    }



    private void eliminarConfiguracion(ConfiguracionPomodoro configuracion) {

        String url = ApiConfig.BASE_URL
                + "configuracionpomodoro&accion=eliminar"
                + "&id_pomodoro=" + configuracion.getIdConfiguracion()
                + "&id_usuario=" + idUsuario;

        StringRequest request = new StringRequest(
                Request.Method.DELETE,
                url,
                response -> {
                    try {
                        JSONObject resultado = new JSONObject(response);

                        if (resultado.getBoolean("success")) {

                            Toast.makeText(this,
                                    resultado.getString("message"),
                                    Toast.LENGTH_SHORT).show();

                            cargarConfiguraciones();

                        } else {
                            Toast.makeText(this,
                                    resultado.getString("message"),
                                    Toast.LENGTH_SHORT).show();
                        }

                    } catch (Exception e) {
                        Toast.makeText(this,
                                "Error al procesar la respuesta",
                                Toast.LENGTH_SHORT).show();
                    }
                },
                error -> Toast.makeText(this,
                        "No se pudo eliminar la configuración",
                        Toast.LENGTH_SHORT).show()
        );

        VolleySingleton.getInstance(this).agregar(request);
    }


}