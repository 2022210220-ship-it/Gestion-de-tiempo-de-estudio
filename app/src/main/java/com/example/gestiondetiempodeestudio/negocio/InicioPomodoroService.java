package com.example.gestiondetiempodeestudio.negocio;

public class InicioPomodoroService
{
    private int ciclosCompletados = 0;
    private boolean pausado = false;
    private boolean finalizado = false;

    private String faseActual = "ESTUDIO";


    public String siguienteFase(int intervaloDescansoLargo) {

        if (faseActual.equals("ESTUDIO")) {

            ciclosCompletados++;

            if (ciclosCompletados % intervaloDescansoLargo == 0) {
                faseActual = "DESCANSO_LARGO";
            } else {
                faseActual = "DESCANSO_CORTO";
            }

        } else {
            faseActual = "ESTUDIO";
        }

        return faseActual;
    }

    public int obtenerDuracionFase(
            int tiempoEstudio,
            int descansoCorto,
            int descansoLargo) {

        switch (faseActual) {

            case "ESTUDIO":
                return tiempoEstudio * 60;

            case "DESCANSO_CORTO":
                return descansoCorto * 60;

            case "DESCANSO_LARGO":
                return descansoLargo * 60;

            default:
                return 0;
        }
    }


    public void pausar() {
        if (!finalizado) {
            pausado = true;
        }
    }


    public void reanudar() {
        if (!finalizado) {
            pausado = false;
        }
    }

    public void finalizar() {
        finalizado = true;
        pausado = false;
    }


    public boolean estaPausado() {
        return pausado;
    }

    public boolean estaFinalizado() {
        return finalizado;
    }

    public int getCiclosCompletados() {
        return ciclosCompletados;
    }

    public String getFaseActual() {
        return faseActual;
    }
}
