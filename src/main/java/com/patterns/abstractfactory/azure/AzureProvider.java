package com.patterns.abstractfactory.azure;

import com.patterns.abstractfactory.CloudProvider;
import com.patterns.abstractfactory.DatabaseService;
import com.patterns.abstractfactory.MessageQueueService;
import com.patterns.abstractfactory.StorageService;

public class AzureProvider implements CloudProvider {
    @Override
    public StorageService createStorageService() {
        return new AzureBlobStorageService();
    }

    @Override
    public MessageQueueService createMessageQueueService() {
        return new ServiceBusMessageQueueService();
    }

    @Override
    public DatabaseService createDatabaseService() {
        return new AzureSQLDatabase();
    }

    @Override
    public String getProviderName() {
        return "Azure";
    }
}
