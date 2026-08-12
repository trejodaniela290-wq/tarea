package com.example.cvapi.model;

import jakarta.validation.constraints.NotNull;

import java.util.ArrayList;
import java.util.List;

public class Cuatrimestre {

    @NotNull
    private Integer numero;

    private List<String> habilidadesTecnicas = new ArrayList<>();
    private List<String> habilidadesBlandas = new ArrayList<>();
    private List<Proyecto> proyectos = new ArrayList<>();
    private List<String> logros = new ArrayList<>();

    public Cuatrimestre() {
    }

    public Cuatrimestre(Integer numero, List<String> habilidadesTecnicas, List<String> habilidadesBlandas,
                         List<Proyecto> proyectos, List<String> logros) {
        this.numero = numero;
        this.habilidadesTecnicas = habilidadesTecnicas;
        this.habilidadesBlandas = habilidadesBlandas;
        this.proyectos = proyectos;
        this.logros = logros;
    }

    public Integer getNumero() {
        return numero;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
    }

    public List<String> getHabilidadesTecnicas() {
        return habilidadesTecnicas;
    }

    public void setHabilidadesTecnicas(List<String> habilidadesTecnicas) {
        this.habilidadesTecnicas = habilidadesTecnicas;
    }

    public List<String> getHabilidadesBlandas() {
        return habilidadesBlandas;
    }

    public void setHabilidadesBlandas(List<String> habilidadesBlandas) {
        this.habilidadesBlandas = habilidadesBlandas;
    }

    public List<Proyecto> getProyectos() {
        return proyectos;
    }

    public void setProyectos(List<Proyecto> proyectos) {
        this.proyectos = proyectos;
    }

    public List<String> getLogros() {
        return logros;
    }

    public void setLogros(List<String> logros) {
        this.logros = logros;
    }
}
