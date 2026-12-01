package com.example.gestiondetiempodeestudio;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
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
import com.example.gestiondetiempodeestudio.negocio.ConfiguracionPomodoroService;
import com.example.gestiondetiempodeestudio.network.ApiConfig;
import com.example.gestiondetiempodeestudio.network.VolleySingleton;

import org.json.JSONObject;

public class Configuracion_Pomodoro extends AppCompatActivity {
    int idUsuario;

    ConfiguracionPomodoroService configuracionService = new ConfiguracionPomodoroService();

    EditText etNombreConfiguracion, etTiempoEstudio,etDescansoCorto, etDescansoLargo,etIntervaloDescansoLargo;
    Button btnGuardarConfiguracion;
    TextView tvCancelarConfiguracionPomodoro;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_configuracion_pomodoro);
        idUsuario = getIntent().getIntExtra("idUsuario", -1);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        etNombreConfiguracion = findViewById(R.id.etNombreConfiguracion);
        etTiempoEstudio = findViewById(R.id.etTiempoEstudio);
        etDescansoCorto = findViewById(R.id.etDescansoCorto);
        etDescansoLargo = findViewById(R.id.etDescansoLargo);
        etIntervaloDescansoLargo = findViewById(R.id.etIntervaloDescansoLargo);
        tvCancelarConfiguracionPomodoro=findViewById(R.id.tvCancelarConfiguracionPomodoro);

        btnGuardarConfiguracion = findViewById(R.id.btnGuardar_configuracion_pomodoro);
        btnGuardarConfiguracion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                registrarConfiguracion() ;

            }
        });

        tvCancelarConfiguracionPomodoro.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });






//menu
        Toolbar toolbar=findViewById(R.id.menu_pomodoro);
        toolbar.setTitle("CONFIG POMODORO");
        setSupportActionBar(toolbar);
    }

    public boolean onCreateOptionsMenu (Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.menu_pomodoro, menu);
        return true;
    }

    public boolean onOptionsItemSelected(@NonNull MenuItem item) {

        switch (item.getTitle().toString()) {
            case "Volver al Inicio":

                Intent i = new Intent(Configuracion_Pomodoro.this, Pantalla_Principal.class);
                i.putExtra("idUsuario", idUsuario);
                startActivity(i);
                finish();
                return true;
        }

        return super.onOptionsItemSelected(item);
    }




    private void registrarConfiguracion() {

        String nombre = etNombreConfiguracion.getText().toString().trim();
        String estudio = etTiempoEstudio.getText().toString().trim();
        String descansoCorto = etDescansoCorto.getText().toString().trim();
        String descansoLargo = etDescansoLargo.getText().toString().trim();
        String intervalo = etIntervaloDescansoLargo.getText().toString().trim();

        String resultado = configuracionService.validarConfiguracion(
                nombre,
                estudio,
                descansoCorto,
                descansoLargo,
                intervalo
        );

        if (resultado != null) {
            Toast.makeText(this, resultado, Toast.LENGTH_SHORT).show();
            return;
        }

        try {

            JSONObject datos = new JSONObject();

            datos.put("id_usuario", idUsuario);
            datos.put("nombre_configuracion", nombre);
            datos.put("tiempo_estudio", Integer.parseInt(estudio));
            datos.put("descanso_corto", Integer.parseInt(descansoCorto));
            datos.put("descanso_largo", Integer.parseInt(descansoLargo));
            datos.put("intervalo_descanso_largo", Integer.parseInt(intervalo));

            // URL del backend
            String url = ApiConfig.BASE_URL
                    + "configuracionpomodoro&accion=registrar";

            // Petición POST
            JsonObjectRequest request = new JsonObjectRequest(
                    Request.Method.POST,
                    url,
                    datos,

                    response -> {
                        try {
                            if (response.getBoolean("success")) {

                                Toast.makeText(this,
                                        response.getString("message"),
                                        Toast.LENGTH_SHORT).show();


                                finish();

                            } else {
                                Toast.makeText(this, response.getString("message"), Toast.LENGTH_SHORT).show();
                            }

                        } catch (Exception e) {
                            Toast.makeText(this, "Error al procesar la respuesta", Toast.LENGTH_SHORT).show();
                        }
                    },

                    error -> Toast.makeText(this, "Error al registrar la configuración", Toast.LENGTH_SHORT).show()
            );

            VolleySingleton.getInstance(this).agregar(request);

        } catch (Exception e) {
            Toast.makeText(this,
                    "Error al preparar los datos",
                    Toast.LENGTH_SHORT).show();
        }
    }


}