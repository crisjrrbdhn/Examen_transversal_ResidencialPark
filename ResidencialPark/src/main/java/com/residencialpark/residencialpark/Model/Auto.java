package com.residencialpark.residencialpark.Model;


public class Auto extends Vehiculo {

    //tarifa mensual adicional de 30.000$ para cuando sea un auto
    private static final int TARIFA = 30000;

    private int numeroPuertas;

    public Auto() {
    }

    public Auto(String patente, String marca, String modelo, String color, int numeroPuertas) {
        super(patente, marca, modelo, color);
        setNumeroPuertas(numeroPuertas);
    }

    public int getNumeroPuertas() {
        return numeroPuertas;
    }

    public void setNumeroPuertas(int numeroPuertas) {
        this.numeroPuertas = numeroPuertas;
    }

    @Override
    public int calcularTarifa() {
        return TARIFA;
    }

    @Override
    public String getTipo() {
        return "Auto";
    }

    @Override
    public int getDatoEspecifico() {
        return numeroPuertas;
    }

    @Override
    public String getDetalle() {
        return "Puertas: " + numeroPuertas;
    }
}
