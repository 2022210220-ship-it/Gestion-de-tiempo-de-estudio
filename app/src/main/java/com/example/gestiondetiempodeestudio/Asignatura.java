package com.example.gestiondetiempodeestudio;

import android.content.Intent;
import android.graphics.Color;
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
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.StringRequest;
import com.example.gestiondetiempodeestudio.clase.AsignaturaAdapter;
import com.example.gestiondetiempodeestudio.model.AsignaturaProyecto;
import com.example.gestiondetiempodeestudio.network.ApiConfig;
import com.example.gestiondetiempodeestudio.network.VolleySingleton;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class Asignatura extends AppCompatActivity {
    Button btn_crear_asignatura;

    RecyclerView rvAsignaturas;
    ArrayList<AsignaturaProyecto> listaAsignaturas;
    AsignaturaAdapter adapter;
    int idUsuario;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_asignatura);
         idUsuario = getIntent().getIntExtra("idUsuario", -1);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        btn_crear_asignatura=findViewById(R.id.btn_crear_asignatura);

        btn_crear_asignatura.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(Asignatura.this,Crear_asignatura.class);
                i.putExtra("idUsuario", idUsuario);
                startActivity(i);

            }
        });

//menu
        Toolbar toolbar=findViewById(R.id.menu_asignatura);
        toolbar.setTitle("ASIGNATURA");
        toolbar.setTitleTextColor(Color.WHITE);
        setSupportActionBar(toolbar);


        //recicle
        rvAsignaturas = findViewById(R.id.rvAsignaturas);
        listaAsignaturas = new ArrayList<>();
        rvAsignaturas.setLayoutManager(new LinearLayoutManager(this));
        adapter = new AsignaturaAdapter(listaAsignaturas, asignatura -> {
            eliminarAsignatura(asignatura);
        });
        rvAsignaturas.setAdapter(adapter);







    }

    @Override
    protected void onResume() {
        super.onResume();listarAsignaturas();
    }
//listaa
    private void listarAsignaturas() {

        String url = ApiConfig.BASE_URL
                + "asignatura_proyecto&accion=listar&id_usuario=" + idUsuario;

        JsonObjectRequest request = new JsonObjectRequest(
                Request.Method.GET,
                url, null,
                response -> {boolean success = response.optBoolean("success");

                    if (success) {JSONArray datos = response.optJSONArray("data");
                        if (datos != null) {
                            listaAsignaturas.clear();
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
                                }

                                adapter.notifyDataSetChanged();

                                if (listaAsignaturas.isEmpty()) {
                                    Toast.makeText(
                                            Asignatura.this, "Todavía no tienes asignaturas registradas", Toast.LENGTH_SHORT
                                    ).show();
                                }

                            } catch (JSONException e) {
                                Toast.makeText(
                                        Asignatura.this, "Error al procesar los datos", Toast.LENGTH_SHORT).show();
                            }
                        }
                    } else {Toast.makeText(Asignatura.this, response.optString("message"), Toast.LENGTH_SHORT
                        ).show();
                    }
                },

                error -> Toast.makeText(Asignatura.this, "Error al consultar asignaturas: " + error.getMessage(),
                        Toast.LENGTH_SHORT
                ).show()
        );

        VolleySingleton.getInstance(this).agregar(request);
    }


//elimina


    private void eliminarAsignatura(AsignaturaProyecto asignatura) {

        String url = ApiConfig.BASE_URL
                + "asignatura_proyecto&accion=eliminar"
                + "&id_asignatura_proyecto=" + asignatura.getIdAsignatura()
                + "&id_usuario=" + asignatura.getIdUsuario();

        Log.d("URL_ELIMINAR", url);

        StringRequest request = new StringRequest(
                Request.Method.DELETE,
                url,
                response -> {
                    try {
                        JSONObject resultado = new JSONObject(response);

                        if (resultado.optBoolean("success")) {
                            listaAsignaturas.remove(asignatura);
                            adapter.notifyDataSetChanged();

                            Toast.makeText(this,
                                    "Asignatura eliminada correctamente",
                                    Toast.LENGTH_SHORT).show();
                        } else {
                            Toast.makeText(this,
                                    resultado.optString("message"),
                                    Toast.LENGTH_SHORT).show();
                        }

                    } catch (JSONException e) {
                        Log.e("ERROR_ELIMINAR", e.toString());
                    }
                },
                error -> {
                    String mensaje = "Error al eliminar";

                    if (error.networkResponse != null
                            && error.networkResponse.data != null) {
                        mensaje = new String(
                                error.networkResponse.data,
                                java.nio.charset.StandardCharsets.UTF_8
                        );
                    }

                    Log.e("ERROR_ELIMINAR", mensaje);

                    Toast.makeText(this, mensaje, Toast.LENGTH_LONG).show();
                }
        );

        VolleySingleton.getInstance(this).agregar(request);
    }


    private void probarRecepcion() {

        String url = ApiConfig.BASE_URL
                + "asignatura_proyecto&accion=probar";

        JSONObject datos = new JSONObject();

        try {
            datos.put("id_asignatura_proyecto", 4);
            datos.put("id_usuario", 2);
        } catch (JSONException e) {
            e.printStackTrace();
        }

        com.android.volley.toolbox.StringRequest request =
                new com.android.volley.toolbox.StringRequest(
                        Request.Method.POST,
                        url,
                        response -> {
                            Log.d("PRUEBA_POST", response);
                        },
                        error -> {
                            Log.e("PRUEBA_POST_ERROR", error.toString());
                        }
                ) {
                    @Override
                    public byte[] getBody() {
                        return datos.toString().getBytes(
                                java.nio.charset.StandardCharsets.UTF_8
                        );
                    }

                    @Override
                    public String getBodyContentType() {
                        return "application/json; charset=utf-8";
                    }
                };

        VolleySingleton.getInstance(this).agregar(request);
    }



    //menu
    public boolean onCreateOptionsMenu (Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.menu_asignatura, menu);
        return true;
    }
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        switch (item.getTitle().toString()) {
            case "Volver al Inicio":


                Intent i =new Intent(Asignatura.this,Pantalla_Principal.class);
                i.putExtra("idUsuario", idUsuario);
                startActivity(i);
        }

        return super.onOptionsItemSelected(item);
    }

}