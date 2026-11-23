package com.example.gestiondetiempodeestudio.negocio;

public class ObjetivoService {
    public String validarObjetivo(
            int idUsuario,
            int idAsignatura,
            String nombre,
            String descripcion) {

        if (idUsuario <= 0) {
            return "Usuario no es válido";
        }

        if (idAsignatura <= 0) {
            return "Seleccione una asignatura";
        }

        if (nombre == null || nombre.trim().isEmpty()) {
            return "Ingrese el nombre del objetivo";
        }

        if (nombre.trim().length() > 150) {
            return "El nombre no debe superar los 150 caracteres";
        }

        return null;
    }
}
