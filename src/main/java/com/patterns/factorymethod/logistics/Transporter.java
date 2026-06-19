package com.patterns.factorymethod.logistics;

/**
 * Patrón Factory Method - Transportistas
 */
public interface Transporter {
    void planShipment();
    void deliverShipment();
    String getTransportType();
}
