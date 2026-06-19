package com.patterns.abstractfactory.azure;

import com.patterns.abstractfactory.StorageService;

public class AzureBlobStorageService implements StorageService {
    @Override
    public void upload(String fileName) {
        System.out.println("  Subiendo " + fileName + " a Azure Blob Storage");
    }

    @Override
    public void download(String fileName) {
        System.out.println("  Descargando " + fileName + " desde Azure Blob Storage");
    }
}
