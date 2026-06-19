package com.patterns.abstractfactory.aws;

import com.patterns.abstractfactory.MessageQueueService;

public class SQSMessageQueueService implements MessageQueueService {
    @Override
    public void sendMessage(String message) {
        System.out.println("  Enviando mensaje a AWS SQS: " + message);
    }

    @Override
    public String receiveMessage() {
        System.out.println("  Recibiendo mensaje de AWS SQS");
        return "Mensaje desde SQS";
    }
}
