package com.example.gestiondetiempodeestudio;

import android.content.Intent;
import android.graphics.Color;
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
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.JsonObjectRequest;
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
        adapter = new AsignaturaAdapter(listaAsignaturas);
        rvAsignaturas.setAdapter(adapter);







    }

    @Override
    protected void onResume() {
        super.onResume();listarAsignaturas();
    }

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
                                            objeto.getInt("idAsignatura"),
                                            objeto.getInt("idUsuario"),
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