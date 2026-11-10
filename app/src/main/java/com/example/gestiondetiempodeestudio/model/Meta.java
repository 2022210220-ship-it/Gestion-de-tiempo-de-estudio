package com.example.gestiondetiempodeestudio.model;

public class Meta {
    private int idMeta;
    private int idAsignaturaProyecto;
    private String semanaInicio;
    private int tiempoObjetivoMinutos;

    public Meta(int idMeta, int idAsignaturaProyecto, String semanaInicio, int tiempoObjetivoMinutos) {
        this.idMeta = idMeta;
        this.idAsignaturaProyecto = idAsignaturaProyecto;
        this.semanaInicio = semanaInicio;
        this.tiempoObjetivoMinutos = tiempoObjetivoMinutos;
    }

    public int getIdMeta() {
        return idMeta;
    }

    public void setIdMeta(int idMeta) {
        this.idMeta = idMeta;
    }

    public int getIdAsignaturaProyecto() {
        return idAsignaturaProyecto;
    }

    public void setIdAsignaturaProyecto(int idAsignaturaProyecto) {
        this.idAsignaturaProyecto = idAsignaturaProyecto;
    }

    public String getSemanaInicio() {
        return semanaInicio;
    }

    public void setSemanaInicio(String semanaInicio) {
        this.semanaInicio = semanaInicio;
    }

    public int getTiempoObjetivoMinutos() {
        return tiempoObjetivoMinutos;
    }

    public void setTiempoObjetivoMinutos(int tiempoObjetivoMinutos) {
        this.tiempoObjetivoMinutos = tiempoObjetivoMinutos;
    }
}
