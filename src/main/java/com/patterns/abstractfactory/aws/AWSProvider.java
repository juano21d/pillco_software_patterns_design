package com.patterns.abstractfactory.aws;

import com.patterns.abstractfactory.CloudProvider;
import com.patterns.abstractfactory.DatabaseService;
import com.patterns.abstractfactory.MessageQueueService;
import com.patterns.abstractfactory.StorageService;

public class AWSProvider implements CloudProvider {
    @Override
    public StorageService createStorageService() {
        return new S3StorageService();
    }

    @Override
    public MessageQueueService createMessageQueueService() {
        return new SQSMessageQueueService();
    }

    @Override
    public DatabaseService createDatabaseService() {
        return new RDSDatabase();
    }

    @Override
    public String getProviderName() {
        return "AWS";
    }
}
