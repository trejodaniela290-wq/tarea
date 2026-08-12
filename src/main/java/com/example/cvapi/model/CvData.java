package com.example.cvapi.model;

import java.util.ArrayList;
import java.util.List;

public class CvData {

    private DatosPersonales datosPersonales = new DatosPersonales();
    private List<Cuatrimestre> cuatrimestres = new ArrayList<>();
    private List<Habilidad> habilidades = new ArrayList<>();
    private List<ExperienciaLaboral> experienciaLaboral = new ArrayList<>();

    public CvData() {
    }

    public CvData(DatosPersonales datosPersonales, List<Cuatrimestre> cuatrimestres) {
        this.datosPersonales = datosPersonales;
        this.cuatrimestres = cuatrimestres;
    }

    public List<Habilidad> getHabilidades() {
        return habilidades;
    }

    public void setHabilidades(List<Habilidad> habilidades) {
        this.habilidades = habilidades;
    }

    public List<ExperienciaLaboral> getExperienciaLaboral() {
        return experienciaLaboral;
    }

    public void setExperienciaLaboral(List<ExperienciaLaboral> experienciaLaboral) {
        this.experienciaLaboral = experienciaLaboral;
    }

    public DatosPersonales getDatosPersonales() {
        return datosPersonales;
    }

    public void setDatosPersonales(DatosPersonales datosPersonales) {
        this.datosPersonales = datosPersonales;
    }

    public List<Cuatrimestre> getCuatrimestres() {
        return cuatrimestres;
    }

    public void setCuatrimestres(List<Cuatrimestre> cuatrimestres) {
        this.cuatrimestres = cuatrimestres;
    }
}
