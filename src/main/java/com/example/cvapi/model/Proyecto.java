package com.example.cvapi.model;

public class Proyecto {

    private String nombre;
    private String tecnologia;
    private String descripcion;

    public Proyecto() {
    }

    public Proyecto(String nombre, String tecnologia, String descripcion) {
        this.nombre = nombre;
        this.tecnologia = tecnologia;
        this.descripcion = descripcion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTecnologia() {
        return tecnologia;
    }

    public void setTecnologia(String tecnologia) {
        this.tecnologia = tecnologia;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}
