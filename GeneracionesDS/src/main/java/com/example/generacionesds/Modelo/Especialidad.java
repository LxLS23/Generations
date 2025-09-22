package com.example.generacionesds.Modelo;

public class Especialidad {
    private int idEspecialidad;
    private String nombre;
    private int idCarrera;
    private String nombreCarrera; // Para mostrar en vistas

    public Especialidad() {}

    public Especialidad(int idEspecialidad, String nombre, int idCarrera) {
        this.idEspecialidad = idEspecialidad;
        this.nombre = nombre;
        this.idCarrera = idCarrera;
    }

    // Getters y Setters
    public int getIdEspecialidad() { return idEspecialidad; }
    public void setIdEspecialidad(int idEspecialidad) { this.idEspecialidad = idEspecialidad; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getIdCarrera() { return idCarrera; }
    public void setIdCarrera(int idCarrera) { this.idCarrera = idCarrera; }

    public String getNombreCarrera() { return nombreCarrera; }
    public void setNombreCarrera(String nombreCarrera) { this.nombreCarrera = nombreCarrera; }
}
