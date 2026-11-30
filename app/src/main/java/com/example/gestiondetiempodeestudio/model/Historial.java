package com.example.gestiondetiempodeestudio.model;

public class Historial {
    private int idInicioPomodoro;
    private int idSesion;
    private int idPomodoro;
    private String nombreTarea;
    private String nombreAsignatura;
    private String nombreConfiguracion;
    private String fechaInicio;
    private String fechaFin;
    private int tiempoTotal;
    private String estado;

    public Historial(int idInicioPomodoro, int idSesion, int idPomodoro, String nombreTarea, String nombreAsignatura, String nombreConfiguracion, String fechaInicio, String fechaFin, int tiempoTotal, String estado) {
        this.idInicioPomodoro = idInicioPomodoro;
        this.idSesion = idSesion;
        this.idPomodoro = idPomodoro;
        this.nombreTarea = nombreTarea;
        this.nombreAsignatura = nombreAsignatura;
        this.nombreConfiguracion = nombreConfiguracion;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.tiempoTotal = tiempoTotal;
        this.estado = estado;
    }

    public int getIdInicioPomodoro() {
        return idInicioPomodoro;
    }

    public void setIdInicioPomodoro(int idInicioPomodoro) {
        this.idInicioPomodoro = idInicioPomodoro;
    }

    public int getIdSesion() {
        return idSesion;
    }

    public void setIdSesion(int idSesion) {
        this.idSesion = idSesion;
    }

    public int getIdPomodoro() {
        return idPomodoro;
    }

    public void setIdPomodoro(int idPomodoro) {
        this.idPomodoro = idPomodoro;
    }

    public String getNombreTarea() {
        return nombreTarea;
    }

    public void setNombreTarea(String nombreTarea) {
        this.nombreTarea = nombreTarea;
    }

    public String getNombreAsignatura() {
        return nombreAsignatura;
    }

    public void setNombreAsignatura(String nombreAsignatura) {
        this.nombreAsignatura = nombreAsignatura;
    }

    public String getNombreConfiguracion() {
        return nombreConfiguracion;
    }

    public void setNombreConfiguracion(String nombreConfiguracion) {
        this.nombreConfiguracion = nombreConfiguracion;
    }

    public String getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(String fechaFin) {
        this.fechaFin = fechaFin;
    }

    public String getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(String fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public int getTiempoTotal() {
        return tiempoTotal;
    }

    public void setTiempoTotal(int tiempoTotal) {
        this.tiempoTotal = tiempoTotal;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
