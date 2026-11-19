package com.example.gestiondetiempodeestudio.negocio;

public class AsignaturaService {
    public String validarAsignatura(
            int idUsuario,
            String nombre,
            String descripcion,
            String tipo)
    {

        if (idUsuario <= 0) {
            return "U suario no es válido";
        }

        if (nombre == null || nombre.trim().isEmpty()) {
            return "Ingrese el nombre de la asignatura";
        }

        if (nombre.trim().length() > 100) {
            return "El nombre no debe superar los 100 caracteres";
        }

        if (descripcion == null || descripcion.trim().isEmpty()) {
            return "Ingrese una descripcion";
        }

        if (!"ASIGNATURA".equals(tipo) && !"PROYECTO".equals(tipo)) {
            return "Seleccione un tipo válido";
        }

        return null;
    }
}
