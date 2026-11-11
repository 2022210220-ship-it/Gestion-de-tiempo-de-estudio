package com.example.gestiondetiempodeestudio;

import android.content.Intent;import android.os.Bundle;import android.view.View;import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.Request;
import com.android.volley.toolbox.JsonObjectRequest;
import com.example.gestiondetiempodeestudio.network.ApiConfig;
import com.example.gestiondetiempodeestudio.network.VolleySingleton;

public class MainActivity extends AppCompatActivity {
 Button btnComenzar;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        btnComenzar=findViewById(R.id.btnComenzar);
        btnComenzar.setOnClickListener(new View.OnClickListener() {
        @Override
            public void onClick(View v) {
            Intent intent=new Intent(MainActivity.this,AccesoActivity.class);
            startActivity(intent);
            }});
    }

}