package com.residencialpark.residencialpark.Model;

public abstract class Vehiculo implements Tarifable {

    private int id;
    private String patente;
    private String marca;
    private String modelo;
    private String color;
    private int costoPagado; // 0 = fue el primer vehículo (gratis)

    public Vehiculo() {
    }

    public Vehiculo(String patente, String marca, String modelo, String color) {
        setPatente(patente);
        setMarca(marca);
        setModelo(modelo);
        setColor(color);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPatente() {
        return patente;
    }

    public void setPatente(String patente) {
        this.patente = patente.trim().toUpperCase();
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca.trim();
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo.trim();
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color.trim();
    }

    public int getCostoPagado() {
        return costoPagado;
    }

    public void setCostoPagado(int costoPagado) {
        this.costoPagado = costoPagado;
    }

    public abstract String getTipo();

    public abstract int getDatoEspecifico();

    public abstract String getDetalle();

    @Override
    public String toString() {
        return getTipo() + " | Patente: " + patente;
    }
}
