package com.example.gestiondetiempodeestudio.model;

public class SesionPlanificada {
    private int idSesion;
    private int idAsignatura;
    private String nombreTarea;
    private String fechaProgramada;

    public SesionPlanificada(int idSesion, int idAsignatura, String nombreTarea, String fechaProgramada) {
        this.idSesion = idSesion;
        this.idAsignatura = idAsignatura;
        this.nombreTarea = nombreTarea;
        this.fechaProgramada = fechaProgramada;
    }

    public int getIdSesion() {
        return idSesion;
    }

    public void setIdSesion(int idSesion) {
        this.idSesion = idSesion;
    }

    public int getIdAsignatura() {
        return idAsignatura;
    }

    public void setIdAsignatura(int idAsignatura) {
        this.idAsignatura = idAsignatura;
    }

    public String getNombreTarea() {
        return nombreTarea;
    }

    public void setNombreTarea(String nombreTarea) {
        this.nombreTarea = nombreTarea;
    }

    public String getFechaProgramada() {
        return fechaProgramada;
    }

    public void setFechaProgramada(String fechaProgramada) {
        this.fechaProgramada = fechaProgramada;
    }
}
