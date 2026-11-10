package com.example.gestiondetiempodeestudio.model;

public class SesionPlanificada {
    private int idSesion;
    private int idAsignaturaProyecto;
    private String nombreTarea;
    private String fechaSesion;
    private int duracionPrevistaMinutos;

    public SesionPlanificada(int idSesion, int idAsignaturaProyecto, String nombreTarea, String fechaSesion, int duracionPrevistaMinutos) {
        this.idSesion = idSesion;
        this.idAsignaturaProyecto = idAsignaturaProyecto;
        this.nombreTarea = nombreTarea;
        this.fechaSesion = fechaSesion;
        this.duracionPrevistaMinutos = duracionPrevistaMinutos;
    }

    public int getIdSesion() {
        return idSesion;
    }

    public void setIdSesion(int idSesion) {
        this.idSesion = idSesion;
    }

    public int getIdAsignaturaProyecto() {
        return idAsignaturaProyecto;
    }

    public void setIdAsignaturaProyecto(int idAsignaturaProyecto) {
        this.idAsignaturaProyecto = idAsignaturaProyecto;
    }

    public String getNombreTarea() {
        return nombreTarea;
    }

    public void setNombreTarea(String nombreTarea) {
        this.nombreTarea = nombreTarea;
    }

    public String getFechaSesion() {
        return fechaSesion;
    }

    public void setFechaSesion(String fechaSesion) {
        this.fechaSesion = fechaSesion;
    }

    public int getDuracionPrevistaMinutos() {
        return duracionPrevistaMinutos;
    }

    public void setDuracionPrevistaMinutos(int duracionPrevistaMinutos) {
        this.duracionPrevistaMinutos = duracionPrevistaMinutos;
    }
}
