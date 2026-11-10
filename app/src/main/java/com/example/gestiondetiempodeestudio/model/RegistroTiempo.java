package com.example.gestiondetiempodeestudio.model;

public class RegistroTiempo {
    private int idRegistro;
    private int idSesion;
    private String fechaRealizacion;
    private int duracionEfectivaMinutos;

    public RegistroTiempo(int idRegistro, int idSesion, String fechaRealizacion, int duracionEfectivaMinutos) {
        this.idRegistro = idRegistro;
        this.idSesion = idSesion;
        this.fechaRealizacion = fechaRealizacion;
        this.duracionEfectivaMinutos = duracionEfectivaMinutos;
    }

    public int getIdRegistro() {
        return idRegistro;
    }

    public void setIdRegistro(int idRegistro) {
        this.idRegistro = idRegistro;
    }

    public int getIdSesion() {
        return idSesion;
    }

    public void setIdSesion(int idSesion) {
        this.idSesion = idSesion;
    }

    public String getFechaRealizacion() {
        return fechaRealizacion;
    }

    public void setFechaRealizacion(String fechaRealizacion) {
        this.fechaRealizacion = fechaRealizacion;
    }

    public int getDuracionEfectivaMinutos() {
        return duracionEfectivaMinutos;
    }

    public void setDuracionEfectivaMinutos(int duracionEfectivaMinutos) {
        this.duracionEfectivaMinutos = duracionEfectivaMinutos;
    }
}
