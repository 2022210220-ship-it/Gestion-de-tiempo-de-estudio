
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
import com.example.gestiondetiempodeestudio.clase.ObjetivoAdapter;
import com.example.gestiondetiempodeestudio.model.Objetivo;
import com.example.gestiondetiempodeestudio.network.ApiConfig;
import com.example.gestiondetiempodeestudio.network.VolleySingleton;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;

public class Objective extends AppCompatActivity {
    Button btn_crear_objetivos;

    RecyclerView rvObjetivos;
    ArrayList<Objetivo> listaObjetivos;
    ObjetivoAdapter adapter;
    int idUsuario;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_objetivo);
        idUsuario = getIntent().getIntExtra("idUsuario", -1);
        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main), (v, insets) -> {
                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars());

                    v.setPadding(systemBars.left, systemBars.top,
                            systemBars.right, systemBars.bottom);

                    return insets;
                });

         btn_crear_objetivos=findViewById(R.id.btn_crear_objetivos);

         btn_crear_objetivos.setOnClickListener(new View.OnClickListener() {
             @Override
             public void onClick(View v) {
                 Intent i = new Intent(Objective.this,Crear_objetivos.class);
                 i.putExtra("idUsuario", idUsuario);
                 startActivity(i);
             }
         });

//menu
        Toolbar toolbar = findViewById(R.id.menu_objetivos);
        toolbar.setTitle("OBJETIVOS");
        setSupportActionBar(toolbar);

//recicle
        rvObjetivos = findViewById(R.id.rvObjetivos);
        listaObjetivos = new ArrayList<>();
        rvObjetivos.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ObjetivoAdapter(
               listaObjetivos,
                objetivo ->eliminarObjetivos(objetivo) ,
                objetivo -> editarObjetivos(objetivo)
        );
        rvObjetivos.setAdapter(adapter);

        rvObjetivos.setAdapter(adapter);



    }
    protected void onResume() {
        super.onResume();

        if (adapter != null && idUsuario != -1) {listarObjetivos();}
    }

    //lita
    private void listarObjetivos() {

        String url = ApiConfig.BASE_URL
                + "objetivo&accion=listar&id_usuario=" + idUsuario;

        JsonObjectRequest request = new JsonObjectRequest(
                Request.Method.GET,
                url,
                null,

                response -> {

                    try {
                        Toast.makeText(this,
                                "Usuario: " + idUsuario,
                                Toast.LENGTH_SHORT).show();

                        listaObjetivos.clear();

                        JSONArray datos = response.getJSONArray("data");
                        Toast.makeText(this,
                                "Objetivos recibidos: " + datos.length(),
                                Toast.LENGTH_SHORT).show();

                        for (int i = 0; i < datos.length(); i++) {

                            JSONObject objeto = datos.getJSONObject(i);

                            int idObjetivo = objeto.getInt("idObjetivo");
                            int idAsignatura = objeto.getInt("idAsignatura");
                            String nombre = objeto.getString("nombre");
                            String descripcion = objeto.isNull("descripcion")
                                    ? ""
                                    : objeto.getString("descripcion");

                            String nombreAsignatura =
                                    objeto.getString("nombreAsignatura");

                            Objetivo objetivo = new Objetivo(
                                    idObjetivo,
                                    idAsignatura,
                                    nombreAsignatura,
                                    nombre,
                                    descripcion
                            );

                            listaObjetivos.add(objetivo);
                        }

                        adapter.notifyDataSetChanged();

                    } catch (Exception e) {
                        e.printStackTrace();
                        Toast.makeText(this, "Error al procesar los objetivos", Toast.LENGTH_SHORT).show();
                    }
                },

                error -> {
                    Toast.makeText(this, "Error al consultar los objetivos", Toast.LENGTH_SHORT).show();error.printStackTrace();
                }
        );

        VolleySingleton.getInstance(this).agregar(request);
    }

//eliminar


    private void eliminarObjetivos(Objetivo objetivo) {

        String url = ApiConfig.BASE_URL
                + "objetivo&accion=eliminar"
                + "&id_objetivo=" + objetivo.getIdObjetivo()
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
                            listaObjetivos.remove(objetivo);
                            adapter.notifyDataSetChanged();
                        }

                    } catch (Exception e) {
                        e.printStackTrace();
                        Toast.makeText(this, "Error al procesar la respuesta", Toast.LENGTH_SHORT).show();
                    }
                },

                error -> {
                    Toast.makeText(this, "Error al eliminar el objetivo", Toast.LENGTH_SHORT).show();

                    error.printStackTrace();
                }
        );

        VolleySingleton.getInstance(this).agregar(request);
    }



//edit
private void editarObjetivos(Objetivo objetivo) {
    Log.e("EDITAR_OBJETIVO", "ID recibido: " + objetivo.getIdObjetivo());
    Intent intent = new Intent(Objective.this, Editar_objetivos.class);
    intent.putExtra("idUsuario", idUsuario);
    intent.putExtra("idObjetivo", objetivo.getIdObjetivo());
    intent.putExtra("idAsignatura", objetivo.getIdAsignatura());
    intent.putExtra("nombre", objetivo.getNombre());
    intent.putExtra("descripcion", objetivo.getDescripcion());
    intent.putExtra("nombreAsignatura", objetivo.getNombreAsignatura());
    startActivity(intent);
}


    //menu
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.menu_objetivos, menu);
        return true;
    }
//menu
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {

        switch (item.getTitle().toString()) {
            case "Volver al Inicio":

                Intent i = new Intent(Objective.this, Pantalla_Principal.class);
                i.putExtra("idUsuario", idUsuario);
                startActivity(i);
                finish();
                return true;
        }

        return super.onOptionsItemSelected(item);
    }
}
