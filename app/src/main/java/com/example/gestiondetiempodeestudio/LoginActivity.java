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
import com.example.gestiondetiempodeestudio.negocio.LoginService;
import com.example.gestiondetiempodeestudio.network.ApiConfig;

import org.json.JSONException;
import org.json.JSONObject;

public class LoginActivity extends AppCompatActivity {
    TextView tvCrearCuenta;
    Button btnIngresar;
    EditText etCorreo, etContrasena;

    LoginService loginService;
    RequestQueue requestQueue;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        loginService=new LoginService();
        requestQueue = Volley.newRequestQueue(this);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.mainLogin), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tvCrearCuenta=findViewById(R.id.tvCrearCuenta);
        etCorreo=findViewById(R.id.etCorreo);
        etContrasena=findViewById(R.id.etContrasena);
        btnIngresar=findViewById(R.id.btnIngresar);
        etCorreo=findViewById(R.id.etCorreo);








        tvCrearCuenta.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(LoginActivity.this, RegistroActivity.class);
                startActivity(i);
            }
        });

        btnIngresar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
               InicioSesion();
            }
        });

    }

    public void InicioSesion(){
        String correo = etCorreo.getText().toString().trim();
        String contrasena = etContrasena.getText().toString();
        String error = loginService.validarLogin(correo, contrasena);
        if (error != null) {
            Toast.makeText(this, error, Toast.LENGTH_SHORT).show();
            return;
        }
        String url = ApiConfig.BASE_URL + "usuario&accion=login";

        JSONObject datos = new JSONObject();

        try {
            datos.put("correo", correo);
            datos.put("contrasena", contrasena);

        } catch (JSONException e) {
            e.printStackTrace();
            Toast.makeText(this, "Errorpreparar los datos", Toast.LENGTH_SHORT).show();
            return;
        }


        JsonObjectRequest peticion = new JsonObjectRequest(
                Request.Method.POST,
                url,
                datos,

                response -> {
                    boolean success = response.optBoolean("success");
                    Toast.makeText(
                            LoginActivity.this,
                            response.toString(),
                            Toast.LENGTH_LONG
                    ).show();
                    String mensaje = response.optString("message");

                    Toast.makeText(
                            LoginActivity.this, mensaje, Toast.LENGTH_SHORT
                    ).show();

                    if (success) {
                        JSONObject usuario = response.optJSONObject("usuario");

                        if (usuario != null) {int idUsuario = usuario.optInt("idUsuario");

                            Intent i = new Intent(LoginActivity.this, Pantalla_Principal.class);
                            i.putExtra("idUsuario", idUsuario);

                            startActivity(i);
                            finish();

                        } else {
                            Toast.makeText(
                                    LoginActivity.this,
                                    "No se encontraron los datos del usuario",
                                    Toast.LENGTH_SHORT
                            ).show();
                        }
                    }
                },

                errorVolley -> {
                    Toast.makeText(
                            LoginActivity.this,
                            "Error  conectar con  servidor: " + errorVolley.toString(),
                            Toast.LENGTH_LONG
                    ).show();
                }
        );

        requestQueue.add(peticion);

    }
}