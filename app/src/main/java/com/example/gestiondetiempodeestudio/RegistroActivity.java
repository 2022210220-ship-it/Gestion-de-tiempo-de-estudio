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
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.example.gestiondetiempodeestudio.negocio.UsuarioService;
import com.example.gestiondetiempodeestudio.network.ApiConfig;

import org.json.JSONException;
import org.json.JSONObject;

public class RegistroActivity extends AppCompatActivity {
    TextView tvVolverLogin;
    EditText etNombres, etApellidos, etCorreoRegistro,etContrasenaRegistro, etConfirmarContrasena;
    Button btnRegistrar;
    UsuarioService usuarioService;
    RequestQueue requestQueue;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_registro);
        usuarioService = new UsuarioService();
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.mainRegistro), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tvVolverLogin=findViewById(R.id.tvVolverLogin);
        etNombres = findViewById(R.id.etNombres);
        etApellidos = findViewById(R.id.etApellidos);
        etCorreoRegistro = findViewById(R.id.etCorreoRegistro);
        etContrasenaRegistro = findViewById(R.id.etContrasenaRegistro);
        etConfirmarContrasena = findViewById(R.id.etConfirmarContrasena);
        btnRegistrar = findViewById(R.id.btnRegistrar);




        requestQueue = Volley.newRequestQueue(this);
        btnRegistrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                registrarUsuario();
            }
        });

        tvVolverLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(RegistroActivity.this, LoginActivity.class);
                startActivity(intent);
            }
        });

    }

    private void registrarUsuario() {
        String nombres = etNombres.getText().toString().trim();
        String apellidos = etApellidos.getText().toString().trim();
        String correo = etCorreoRegistro.getText().toString().trim();
        String contrasena = etContrasenaRegistro.getText().toString();
        String confirmar = etConfirmarContrasena.getText().toString();

        String error = usuarioService.validarRegistro(nombres, apellidos, correo, contrasena, confirmar);

        if (error != null) {Toast.makeText(this, error, Toast.LENGTH_SHORT).show();
            return;
        }
        String url = ApiConfig.BASE_URL + "usuario&accion=registro";

        JSONObject datos = new JSONObject();

        try {
            datos.put("nombres", nombres);
            datos.put("apellidos", apellidos);
            datos.put("correo", correo);
            datos.put("contrasena", contrasena);
            datos.put("confirmar_contrasena", confirmar);

        } catch (JSONException e) {
            e.printStackTrace();
        }


        JsonObjectRequest peticion = new JsonObjectRequest(
                Request.Method.POST,
                url,
                datos,

                response -> {
                    boolean success = response.optBoolean("success");
                    String mensaje = response.optString("message");

                    Toast.makeText(
                            RegistroActivity.this, mensaje, Toast.LENGTH_SHORT).show();

                    if (success) {
                        Intent i = new Intent(RegistroActivity.this, LoginActivity.class);

                        startActivity(i);
                        finish();
                    }
                },

                errorVolley -> {
                    Toast.makeText(
                            RegistroActivity.this,
                            "Error al conectar cal servidor: " + errorVolley.toString(), Toast.LENGTH_LONG).show();
                }
        );

        requestQueue.add(peticion);

    }
}