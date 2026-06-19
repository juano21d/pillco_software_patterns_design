package com.patterns.abstractfactory;

/**
 * Patrón Abstract Factory - Servicios en la Nube
 * Garantiza que no se mezclen componentes de diferentes proveedores
 */
public interface CloudProvider {
    StorageService createStorageService();
    MessageQueueService createMessageQueueService();
    DatabaseService createDatabaseService();
    String getProviderName();
}
