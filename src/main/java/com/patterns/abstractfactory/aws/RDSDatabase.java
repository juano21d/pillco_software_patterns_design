package com.patterns.abstractfactory.aws;

import com.patterns.abstractfactory.DatabaseService;

public class RDSDatabase implements DatabaseService {
    @Override
    public void connect() {
        System.out.println("  Conectando a AWS RDS");
    }

    @Override
    public void disconnect() {
        System.out.println("  Desconectando de AWS RDS");
    }

    @Override
    public String query(String sql) {
        System.out.println("  Ejecutando en AWS RDS: " + sql);
        return "Resultados de RDS";
    }
}
