package com.example.gestiondetiempodeestudio.model;

public class AsignaturaProyecto {
    private int idAsignaturaProyecto;
    private String nombre;
    private String descripcion;
    private String tipo;

    public AsignaturaProyecto(int idAsignaturaProyecto, String descripcion, String nombre, String tipo) {
        this.idAsignaturaProyecto = idAsignaturaProyecto;
        this.descripcion = descripcion;
        this.nombre = nombre;
        this.tipo = tipo;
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

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
}
