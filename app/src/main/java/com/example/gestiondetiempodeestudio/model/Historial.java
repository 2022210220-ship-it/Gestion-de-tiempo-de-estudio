package com.example.gestiondetiempodeestudio.model;

public class Historial {
    private String nombreAsignatura;
    private String nombreTarea;
    private String fechaSesion;
    private int tiempoPrevisto;
    private int tiempoEfectivo;

    public Historial(String nombreAsignatura, int tiempoPrevisto, String fechaSesion, String nombreTarea, int tiempoEfectivo) {
        this.nombreAsignatura = nombreAsignatura;
        this.tiempoPrevisto = tiempoPrevisto;
        this.fechaSesion = fechaSesion;
        this.nombreTarea = nombreTarea;
        this.tiempoEfectivo = tiempoEfectivo;
    }

    public String getNombreAsignatura() {
        return nombreAsignatura;
    }

    public void setNombreAsignatura(String nombreAsignatura) {
        this.nombreAsignatura = nombreAsignatura;
    }

    public String getNombreTarea() {
        return nombreTarea;
    }

    public void setNombreTarea(String nombreTarea) {
        this.nombreTarea = nombreTarea;
    }

    public int getTiempoPrevisto() {
        return tiempoPrevisto;
    }

    public void setTiempoPrevisto(int tiempoPrevisto) {
        this.tiempoPrevisto = tiempoPrevisto;
    }

    public String getFechaSesion() {
        return fechaSesion;
    }

    public void setFechaSesion(String fechaSesion) {
        this.fechaSesion = fechaSesion;
    }

    public int getTiempoEfectivo() {
        return tiempoEfectivo;
    }

    public void setTiempoEfectivo(int tiempoEfectivo) {
        this.tiempoEfectivo = tiempoEfectivo;
    }
}
