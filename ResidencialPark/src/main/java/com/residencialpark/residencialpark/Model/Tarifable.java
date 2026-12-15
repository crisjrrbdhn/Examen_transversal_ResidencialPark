package com.residencialpark.residencialpark.Model;


 //Contrato que cumple todo vehículo que puede pagar un estacionamiento adicional
public interface Tarifable {

    //aca calcula la tarifa dependiendo del tipo de vehiculo
    int calcularTarifa();
}
