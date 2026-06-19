package com.patterns.factorymethod.logistics;

public class SeaTransporter implements Transporter {
    @Override
    public void planShipment() {
        System.out.println("Planificando envío marítimo (rutas marítimas)");
    }

    @Override
    public void deliverShipment() {
        System.out.println("Entregando por transporte marítimo");
    }

    @Override
    public String getTransportType() {
        return "Marítimo";
    }
}
