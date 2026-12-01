package com.example.gestiondetiempodeestudio;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.Request;
import com.android.volley.toolbox.JsonObjectRequest;
import com.example.gestiondetiempodeestudio.negocio.ConfiguracionPomodoroService;
import com.example.gestiondetiempodeestudio.network.ApiConfig;
import com.example.gestiondetiempodeestudio.network.VolleySingleton;

import org.json.JSONObject;

public class Editar_configuracionPomodoro extends AppCompatActivity {
    int idUsuario;
    int idPomodoro;

    EditText etNombreConfiguracionEditPomo,etTiempoEstudioEditPomo,etDescansoCortoEditPomo,etDescansoLargoEditPomo,etIntervaloDescansoLargoEditPomo;

    Button btnGuardarConfiguracionEdit;
    TextView tvCancelarConfiguracionPomodoro;
    ConfiguracionPomodoroService configuracionService = new ConfiguracionPomodoroService();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_editar_configuracion_pomodoro);
        idUsuario = getIntent().getIntExtra("idUsuario", -1);
        idPomodoro = getIntent().getIntExtra("idPomodoro", -1);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        etNombreConfiguracionEditPomo = findViewById(R.id.etNombreConfiguracionEditPomo);
        etTiempoEstudioEditPomo = findViewById(R.id.etTiempoEstudioEditPomo);
        etDescansoCortoEditPomo = findViewById(R.id.etDescansoCortoEditPomo);
        etDescansoLargoEditPomo = findViewById(R.id.etDescansoLargoEditPomo);
        etIntervaloDescansoLargoEditPomo = findViewById(R.id.etIntervaloDescansoLargoEditPomo);

        btnGuardarConfiguracionEdit = findViewById(R.id.btnGuardar_configuracion_pomodoroEdit);
        tvCancelarConfiguracionPomodoro = findViewById(R.id.tvCancelarConfiguracionPomodoro);


        Intent intent = getIntent();
        etNombreConfiguracionEditPomo.setText(intent.getStringExtra("nombreConfiguracion"));
        etTiempoEstudioEditPomo.setText(String.valueOf(intent.getIntExtra("tiempoEstudio", 0)));
        etDescansoCortoEditPomo.setText(String.valueOf(intent.getIntExtra("descansoCorto", 0)));
        etDescansoLargoEditPomo.setText(String.valueOf(intent.getIntExtra("descansoLargo", 0)));
        etIntervaloDescansoLargoEditPomo.setText(String.valueOf(intent.getIntExtra("intervaloDescansoLargo", 0)));


        btnGuardarConfiguracionEdit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                actualizarConfiguracion();

            }
        });

        tvCancelarConfiguracionPomodoro.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }


    private void actualizarConfiguracion() {

        String nombre = etNombreConfiguracionEditPomo.getText().toString().trim();
        String estudio = etTiempoEstudioEditPomo.getText().toString().trim();
        String descansoCorto = etDescansoCortoEditPomo.getText().toString().trim();
        String descansoLargo = etDescansoLargoEditPomo.getText().toString().trim();
        String intervalo = etIntervaloDescansoLargoEditPomo.getText().toString().trim();

        // Validar campos mediante la clase de negocio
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

            datos.put("id_pomodoro", idPomodoro);
            datos.put("id_usuario", idUsuario);
            datos.put("nombre_configuracion", nombre);
            datos.put("tiempo_estudio", Integer.parseInt(estudio));
            datos.put("descanso_corto", Integer.parseInt(descansoCorto));
            datos.put("descanso_largo", Integer.parseInt(descansoLargo));
            datos.put("intervalo_descanso_largo", Integer.parseInt(intervalo));

            String url = ApiConfig.BASE_URL
                    + "configuracionpomodoro&accion=actualizar";

            JsonObjectRequest request = new JsonObjectRequest(
                    Request.Method.PUT,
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

                    error -> Toast.makeText(this, "Error al actualizar la configuración", Toast.LENGTH_SHORT).show()
            );

            VolleySingleton.getInstance(this).agregar(request);

        } catch (Exception e) {
            Toast.makeText(this, "Error al preparar los datos", Toast.LENGTH_SHORT).show();
        }
    }

}