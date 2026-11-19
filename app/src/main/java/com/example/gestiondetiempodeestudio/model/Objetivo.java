package com.example.gestiondetiempodeestudio.model;

public class Objetivo {
    private int idObjetivo;
    private int idAsignatura;
    private String nombreAsignatura;
    private String nombre;
    private String descripcion;


    public Objetivo(int idObjetivo, int idAsignatura, String nombreAsignatura, String nombre, String descripcion) {
        this.idObjetivo = idObjetivo;
        this.idAsignatura = idAsignatura;
        this.nombreAsignatura = nombreAsignatura;
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    public int getIdObjetivo() {
        return idObjetivo;
    }

    public void setIdObjetivo(int idObjetivo) {
        this.idObjetivo = idObjetivo;
    }

    public int getIdAsignatura() {
        return idAsignatura;
    }

    public void setIdAsignatura(int idAsignatura) {
        this.idAsignatura = idAsignatura;
    }

    public String getNombreAsignatura() {
        return nombreAsignatura;
    }

    public void setNombreAsignatura(String nombreAsignatura) {
        this.nombreAsignatura = nombreAsignatura;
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
