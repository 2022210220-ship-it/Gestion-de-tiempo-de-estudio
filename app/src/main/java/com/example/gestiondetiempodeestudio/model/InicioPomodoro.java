package com.example.gestiondetiempodeestudio.model;

public class InicioPomodoro {
    private int idInicioPomodoro;
    private int idSesion;
    private int idPomodoro;
    private String fechaInicio;
    private String fechaFin;
    private String estado;

    public InicioPomodoro(int idInicioPomodoro, int idSesion, int idPomodoro, String fechaInicio, String fechaFin, String estado) {
        this.idInicioPomodoro = idInicioPomodoro;
        this.idSesion = idSesion;
        this.idPomodoro = idPomodoro;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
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

    public String getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(String fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public int getIdPomodoro() {
        return idPomodoro;
    }

    public void setIdPomodoro(int idPomodoro) {
        this.idPomodoro = idPomodoro;
    }

    public String getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(String fechaFin) {
        this.fechaFin = fechaFin;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
