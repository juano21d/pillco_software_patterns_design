package com.patterns.factorymethod.logistics;

public class AirTransporter implements Transporter {
    @Override
    public void planShipment() {
        System.out.println("Planificando envío aéreo (rutas aéreas)");
    }

    @Override
    public void deliverShipment() {
        System.out.println("Entregando por transporte aéreo");
    }

    @Override
    public String getTransportType() {
        return "Aéreo";
    }
}
