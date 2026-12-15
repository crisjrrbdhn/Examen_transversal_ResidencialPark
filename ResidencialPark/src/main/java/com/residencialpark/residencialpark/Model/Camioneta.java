package com.residencialpark.residencialpark.Model;


public class Camioneta extends Vehiculo {

    //tarifa mensual adicional de 40.000$ para cuando sea una camioneta
    private static final int TARIFA = 40000;

    private int capacidadCarga;

    public Camioneta() {
    }

    public Camioneta(String patente, String marca, String modelo, String color, int capacidadCarga) {
        super(patente, marca, modelo, color);
        setCapacidadCarga(capacidadCarga);
    }

    public int getCapacidadCarga() {
        return capacidadCarga;
    }

    public void setCapacidadCarga(int capacidadCarga) {
        this.capacidadCarga = capacidadCarga;
    }

    @Override
    public int calcularTarifa() {
        return TARIFA;
    }

    @Override
    public String getTipo() {
        return "Camioneta";
    }

    @Override
    public int getDatoEspecifico() {
        return capacidadCarga;
    }

    @Override
    public String getDetalle() {
        return "Carga: " + capacidadCarga + " kg";
    }
}
