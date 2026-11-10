package com.example.gestiondetiempodeestudio.model;

public class ConfiguracionPomodoro {
    private int idConfiguracion;
    private int idUsuario;
    private int tiempoEstudio;
    private int descansoCorto;
    private int descansoLargo;

    public ConfiguracionPomodoro(int idConfiguracion, int descansoLargo, int descansoCorto, int idUsuario, int tiempoEstudio) {
        this.idConfiguracion = idConfiguracion;
        this.descansoLargo = descansoLargo;
        this.descansoCorto = descansoCorto;
        this.idUsuario = idUsuario;
        this.tiempoEstudio = tiempoEstudio;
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
}
