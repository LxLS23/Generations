package com.example.generacionesds.Modelo;

public class Generacion {
    private int idGeneracion;
    private String numeroGeneracion;
    private int periodoAnio;
    private String periodoMes;

    public Generacion() {}

    public Generacion(int idGeneracion, String numeroGeneracion, int periodoAnio, String periodoMes) {
        this.idGeneracion = idGeneracion;
        this.numeroGeneracion = numeroGeneracion;
        this.periodoAnio = periodoAnio;
        this.periodoMes = periodoMes;
    }

    // Getters y Setters
    public int getIdGeneracion() { return idGeneracion; }
    public void setIdGeneracion(int idGeneracion) { this.idGeneracion = idGeneracion; }

    public String getNumeroGeneracion() { return numeroGeneracion; }
    public void setNumeroGeneracion(String numeroGeneracion) { this.numeroGeneracion = numeroGeneracion; }

    public int getPeriodoAnio() { return periodoAnio; }
    public void setPeriodoAnio(int periodoAnio) { this.periodoAnio = periodoAnio; }

    public String getPeriodoMes() { return periodoMes; }
    public void setPeriodoMes(String periodoMes) { this.periodoMes = periodoMes; }
}