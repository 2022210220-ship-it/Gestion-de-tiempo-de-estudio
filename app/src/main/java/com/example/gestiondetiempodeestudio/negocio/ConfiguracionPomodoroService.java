package com.example.gestiondetiempodeestudio.negocio;

public class ConfiguracionPomodoroService {
    public String validarConfiguracion(
            String nombre,
            String tiempoEstudio,
            String descansoCorto,
            String descansoLargo,
            String intervaloDescansoLargo) {

        if (nombre == null || nombre.trim().isEmpty()) {
            return "Ingrese el nombre de la configuración";
        }

        if (tiempoEstudio == null || tiempoEstudio.trim().isEmpty()) {
            return "Ingrese el tiempo de estudio";
        }

        if (descansoCorto == null || descansoCorto.trim().isEmpty()) {
            return "Ingrese el descanso corto";
        }

        if (descansoLargo == null || descansoLargo.trim().isEmpty()) {
            return "Ingrese el descanso largo";
        }

        if (intervaloDescansoLargo == null ||
                intervaloDescansoLargo.trim().isEmpty()) {
            return "Ingrese el intervalo de descanso largo";
        }

        return null;
    }
}
