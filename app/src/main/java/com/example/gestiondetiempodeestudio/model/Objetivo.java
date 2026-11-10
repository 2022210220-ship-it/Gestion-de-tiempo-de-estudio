package com.example.gestiondetiempodeestudio.model;

public class Objetivo {
    private int idObjetivo;
    private int idAsignaturaProyecto;
    private String nombre;
    private String descripcion;

    public Objetivo(int idObjetivo, int idAsignaturaProyecto, String nombre, String descripcion) {
        this.idObjetivo = idObjetivo;
        this.idAsignaturaProyecto = idAsignaturaProyecto;
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    public int getIdObjetivo() {
        return idObjetivo;
    }

    public void setIdObjetivo(int idObjetivo) {
        this.idObjetivo = idObjetivo;
    }

    public int getIdAsignaturaProyecto() {
        return idAsignaturaProyecto;
    }

    public void setIdAsignaturaProyecto(int idAsignaturaProyecto) {
        this.idAsignaturaProyecto = idAsignaturaProyecto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}
