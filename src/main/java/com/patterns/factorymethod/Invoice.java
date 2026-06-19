package com.patterns.factorymethod;

public class Invoice implements Document {
    @Override
    public void create() {
        System.out.println("Creando nueva factura...");
    }

    @Override
    public void configure() {
        System.out.println("Configurando factura (número, fecha, items)");
    }

    @Override
    public void open() {
        System.out.println("Abriendo factura en editor");
    }
}
