package com.example.gestiondetiempodeestudio.negocio;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class SesionPlanificadaService {
    public String validarSesionPlanificada(
            int idUsuario,
            int idAsignatura,
            String nombreTarea,
            String fechaProgramada) {

        if (idUsuario <= 0) {
            return "Usuario no es válido";
        }

        if (idAsignatura <= 0) {
            return "Seleccione una asignatura";
        }

        if (nombreTarea == null || nombreTarea.trim().isEmpty()) {
            return "Ingrese el nombre de la tarea";
        }

        if (nombreTarea.trim().length() > 150) {
            return "El nombre  tarea no debe superar los 150 caracteres";
        }

        if (fechaProgramada == null || fechaProgramada.trim().isEmpty()) {
            return "Seleccione  fecha para la sesión";
        }

        SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        formato.setLenient(false);

        try {
            Date fechaSeleccionada = formato.parse(fechaProgramada.trim());

            String fechaActualTexto = formato.format(new Date());
            Date fechaActual = formato.parse(fechaActualTexto);

            if (fechaSeleccionada == null || fechaSeleccionada.before(fechaActual)) {
                return "La fecha  sesión no puede ser anterior a hoy";
            }

        } catch (ParseException e) {
            return "La fecha seleccionada no tiene  formato válido";
        }

        return null;
    }
}
