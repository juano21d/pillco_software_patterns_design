package com.patterns.abstractfactory.azure;

import com.patterns.abstractfactory.DatabaseService;

public class AzureSQLDatabase implements DatabaseService {
    @Override
    public void connect() {
        System.out.println("  Conectando a Azure SQL Database");
    }

    @Override
    public void disconnect() {
        System.out.println("  Desconectando de Azure SQL Database");
    }

    @Override
    public String query(String sql) {
        System.out.println("  Ejecutando en Azure SQL: " + sql);
        return "Resultados de Azure SQL";
    }
}
