package com.patterns.abstractfactory;

public interface MessageQueueService {
    void sendMessage(String message);
    String receiveMessage();
}
