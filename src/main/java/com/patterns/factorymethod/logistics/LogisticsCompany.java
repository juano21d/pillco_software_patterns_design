package com.patterns.factorymethod.logistics;

/**
 * Factory Method - Determinador de transportista
 */
public class LogisticsCompany {
    public Transporter createTransporterByRoute(String origin, String destination) {
        // Lógica para determinar el transportista según la ruta
        if (isInternational(origin, destination)) {
            return new AirTransporter();
        } else if (isCoastal(origin) || isCoastal(destination)) {
            return new SeaTransporter();
        } else {
            return new GroundTransporter();
        }
    }
    
    private boolean isInternational(String origin, String destination) {
        return !origin.split("-")[0].equals(destination.split("-")[0]);
    }
    
    private boolean isCoastal(String location) {
        return location.contains("COAST") || location.contains("PUERTO");
    }
    
    public void shipPackage(String origin, String destination) {
        Transporter transporter = createTransporterByRoute(origin, destination);
        System.out.println("\nEnvío de " + origin + " a " + destination);
        System.out.println("Transportista asignado: " + transporter.getTransportType());
        transporter.planShipment();
        transporter.deliverShipment();
    }
}
