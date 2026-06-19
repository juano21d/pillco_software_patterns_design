package com.patterns.factorymethod.logistics;

public class GroundTransporter implements Transporter {
    @Override
    public void planShipment() {
        System.out.println("Planificando envío terrestre (carreteras, autopistas)");
    }

    @Override
    public void deliverShipment() {
        System.out.println("Entregando por transporte terrestre");
    }

    @Override
    public String getTransportType() {
        return "Terrestre";
    }
}
