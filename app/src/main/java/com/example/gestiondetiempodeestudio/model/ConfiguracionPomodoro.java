package com.example.gestiondetiempodeestudio.model;

public class ConfiguracionPomodoro {
    private int idConfiguracion;
    private int idUsuario;
    private String nombreConfiguracion;
    private int tiempoEstudio;
    private int descansoCorto;
    private int descansoLargo;
    private int intervaloDescansoLargo;




    public ConfiguracionPomodoro(int idConfiguracion, int idUsuario, String nombreConfiguracion, int tiempoEstudio, int descansoCorto, int descansoLargo, int intervaloDescansoLargo) {
        this.idConfiguracion = idConfiguracion;
        this.idUsuario = idUsuario;
        this.nombreConfiguracion = nombreConfiguracion;
        this.tiempoEstudio = tiempoEstudio;
        this.descansoCorto = descansoCorto;
        this.descansoLargo = descansoLargo;
        this.intervaloDescansoLargo = intervaloDescansoLargo;
    }

    public int getIdConfiguracion() {
        return idConfiguracion;
    }

    public void setIdConfiguracion(int idConfiguracion) {
        this.idConfiguracion = idConfiguracion;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombreConfiguracion() {
        return nombreConfiguracion;
    }

    public void setNombreConfiguracion(String nombreConfiguracion) {
        this.nombreConfiguracion = nombreConfiguracion;
    }

    public int getTiempoEstudio() {
        return tiempoEstudio;
    }

    public void setTiempoEstudio(int tiempoEstudio) {
        this.tiempoEstudio = tiempoEstudio;
    }

    public int getDescansoCorto() {
        return descansoCorto;
    }

    public void setDescansoCorto(int descansoCorto) {
        this.descansoCorto = descansoCorto;
    }

    public int getDescansoLargo() {
        return descansoLargo;
    }

    public void setDescansoLargo(int descansoLargo) {
        this.descansoLargo = descansoLargo;
    }

    public int getIntervaloDescansoLargo() {
        return intervaloDescansoLargo;
    }

    public void setIntervaloDescansoLargo(int intervaloDescansoLargo) {
        this.intervaloDescansoLargo = intervaloDescansoLargo;
    }
}
