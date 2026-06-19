package com.patterns.abstractfactory.aws;

import com.patterns.abstractfactory.StorageService;

public class S3StorageService implements StorageService {
    @Override
    public void upload(String fileName) {
        System.out.println("  Subiendo " + fileName + " a AWS S3");
    }

    @Override
    public void download(String fileName) {
        System.out.println("  Descargando " + fileName + " desde AWS S3");
    }
}
