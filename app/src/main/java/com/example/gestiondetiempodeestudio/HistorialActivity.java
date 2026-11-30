package com.example.gestiondetiempodeestudio;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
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
import com.example.gestiondetiempodeestudio.clase.HistorialAdapter;
import com.example.gestiondetiempodeestudio.model.Historial;
import com.example.gestiondetiempodeestudio.network.ApiConfig;
import com.example.gestiondetiempodeestudio.network.VolleySingleton;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class HistorialActivity extends AppCompatActivity {

    RecyclerView rvHistorial;
    ArrayList<Historial> listaHistorial;
    HistorialAdapter adapter;
    int idUsuario;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_historial);
        idUsuario = getIntent().getIntExtra("idUsuario", -1);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
                    Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                    v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);return insets;
                });

        Toolbar toolbar = findViewById(R.id.menu_historial);
        toolbar.setTitle("HISTORIAL");
        setSupportActionBar(toolbar);

        rvHistorial = findViewById(R.id.rvHistorial);
        listaHistorial = new ArrayList<>();
        rvHistorial.setLayoutManager(new LinearLayoutManager(this));
        adapter = new HistorialAdapter(listaHistorial, historial -> {
            confirmarEliminacion(historial);});
        rvHistorial.setAdapter(adapter);
        listarHistorial();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.menu_historial, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {

        switch (item.getTitle().toString()) {

            case "Volver al Inicio":
                Log.d("ID_HISTORIAL", "Usuario enviado: " + idUsuario);

                Intent i = new Intent(HistorialActivity.this, Pantalla_Principal.class);
                i.putExtra("idUsuario", idUsuario);
                startActivity(i);
                finish();
                return true;
        }

        return super.onOptionsItemSelected(item);
    }


    // lista historia
    private void listarHistorial() {

        String url = ApiConfig.BASE_URL
                + "inicio_pomodoro&accion=listar_historial&id_usuario="
                + idUsuario;

        JsonObjectRequest request = new JsonObjectRequest(
                Request.Method.GET,
                url,
                null,

                response -> {

                    try {

                        if (response.getBoolean("success")) {

                            JSONArray datos = response.getJSONArray("data");

                            listaHistorial.clear();

                            for (int i = 0; i < datos.length(); i++) {

                                JSONObject objeto = datos.getJSONObject(i);

                                Historial historial = new Historial(
                                        objeto.getInt("idInicioPomodoro"),
                                        objeto.getInt("idSesion"),
                                        objeto.getInt("idPomodoro"),
                                        objeto.getString("nombreTarea"),
                                        objeto.getString("nombreAsignatura"),
                                        objeto.getString("nombreConfiguracion"),
                                        objeto.getString("fechaInicio"),
                                        objeto.getString("fechaFin"),
                                        objeto.getInt("tiempoTotal"),
                                        objeto.getString("estado")
                                );

                                listaHistorial.add(historial);
                            }

                            adapter.notifyDataSetChanged();

                        }

                    } catch (JSONException e) {
                        e.printStackTrace();
                    }

                },

                error -> {
                    Log.e("ERROR_HISTORIAL", "Error: " + error.toString());
                }
        );

        VolleySingleton.getInstance(this).agregar(request);
    }

    //eliminar
    private void confirmarEliminacion(Historial historial) {
        eliminarHistorial(historial);
    }

    private void eliminarHistorial(Historial historial) {

        String url = ApiConfig.BASE_URL
                + "inicio_pomodoro&accion=eliminar_historial"
                + "&id_inicio_pomodoro=" + historial.getIdInicioPomodoro()
                + "&id_usuario=" + idUsuario;

        JsonObjectRequest request = new JsonObjectRequest(
                Request.Method.DELETE,
                url,
                null,

                response -> {

                    try {

                        if (response.getBoolean("success")) {

                            listaHistorial.remove(historial);
                            adapter.notifyDataSetChanged();

                            Toast.makeText(
                                    this,
                                    "Historial eliminado correctamente",
                                    Toast.LENGTH_SHORT
                            ).show();

                        } else {

                            Toast.makeText(
                                    this,
                                    response.getString("message"),
                                    Toast.LENGTH_SHORT
                            ).show();
                        }

                    } catch (JSONException e) {
                        e.printStackTrace();
                    }

                },

                error -> {

                    Log.e("ERROR_ELIMINAR", error.toString());

                    if (error.networkResponse != null) {
                        Log.e("CODIGO_HTTP",
                                String.valueOf(error.networkResponse.statusCode));

                        String respuesta = new String(
                                error.networkResponse.data,
                                java.nio.charset.StandardCharsets.UTF_8
                        );

                        Log.e("RESPUESTA_PHP", respuesta);
                    }

                    Toast.makeText(
                            this,
                            "No se pudo eliminar el historial",
                            Toast.LENGTH_SHORT
                    ).show();
                }
        );

        VolleySingleton.getInstance(this).agregar(request);
    }

}
