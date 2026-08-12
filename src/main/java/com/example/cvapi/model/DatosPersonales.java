package com.example.cvapi.model;

public class DatosPersonales {

    private String nombre;
    private String email;
    private String telefono;
    private String universidad;
    private String carrera;

    public DatosPersonales() {
    }

    public DatosPersonales(String nombre, String email, String telefono, String universidad, String carrera) {
        this.nombre = nombre;
        this.email = email;
        this.telefono = telefono;
        this.universidad = universidad;
        this.carrera = carrera;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getUniversidad() {
        return universidad;
    }

    public void setUniversidad(String universidad) {
        this.universidad = universidad;
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }
}
