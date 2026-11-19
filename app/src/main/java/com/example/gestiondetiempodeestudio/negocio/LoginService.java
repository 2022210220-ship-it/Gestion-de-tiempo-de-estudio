package com.example.gestiondetiempodeestudio.negocio;

public class LoginService {
    public String validarLogin(String correo, String contrasena) {

        if (correo == null || correo.trim().isEmpty() || contrasena == null || contrasena.isEmpty()) {

            return "Completa todos los campos";
        }

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            return "Ingresa un correo electrónico válido";
        }

        return null;
    }
}
