package com.example.gestiondetiempodeestudio.negocio;

public class UsuarioService {

    public String validarRegistro(String nombres, String apellidos,String correo, String contrasena, String confirmarContrasena) {

        if (nombres == null || nombres.trim().isEmpty() || apellidos == null || apellidos.trim().isEmpty() ||
                correo == null || correo.trim().isEmpty() || contrasena == null || contrasena.isEmpty() ||
                confirmarContrasena == null || confirmarContrasena.isEmpty()) {

            return "Completa todos los campos por qe son obligatorios";
        }

        if (nombres.length() > 50 || apellidos.length() > 50) {
            return "Nombres y apellidos no deben superar los 50 caracteres";
        }


        if (correo.length() > 70) {
            return "El correo no debe superar los 70 caracteres";
        }

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            return "Ingresa un correo electrónico válido";
        }


        if (!contrasena.equals(confirmarContrasena)) {
            return "Las contraseñas no coinciden ,verifique";
        }

        return null;
    }
}
