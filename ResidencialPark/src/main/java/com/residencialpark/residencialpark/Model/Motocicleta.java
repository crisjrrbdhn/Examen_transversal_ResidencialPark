package com.residencialpark.residencialpark.Model;


public class Motocicleta extends Vehiculo {
    //tarifa mensual adicional de 15.000$ para cuando sea una moto
    private static final int TARIFA = 15000;

    private int cilindrada;

    public Motocicleta() {
    }

    public Motocicleta(String patente, String marca, String modelo, String color, int cilindrada) {
        super(patente, marca, modelo, color);
        setCilindrada(cilindrada);
    }

    public int getCilindrada() {
        return cilindrada;
    }

    public void setCilindrada(int cilindrada) {

        this.cilindrada = cilindrada;
    }

    @Override
    public int calcularTarifa() {
        return TARIFA;
    }

    @Override
    public String getTipo() {
        return "Motocicleta";
    }

    @Override
    public int getDatoEspecifico() {
        return cilindrada;
    }

    @Override
    public String getDetalle() {
        return "Cilindrada: " + cilindrada + " cc";
    }
}
