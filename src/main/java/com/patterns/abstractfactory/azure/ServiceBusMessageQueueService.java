package com.patterns.abstractfactory.azure;

import com.patterns.abstractfactory.MessageQueueService;

public class ServiceBusMessageQueueService implements MessageQueueService {
    @Override
    public void sendMessage(String message) {
        System.out.println("  Enviando mensaje a Azure Service Bus: " + message);
    }

    @Override
    public String receiveMessage() {
        System.out.println("  Recibiendo mensaje de Azure Service Bus");
        return "Mensaje desde Service Bus";
    }
}
