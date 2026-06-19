package com.patterns.factorymethod;

public class Letter implements Document {
    @Override
    public void create() {
        System.out.println("Creando nueva carta...");
    }

    @Override
    public void configure() {
        System.out.println("Configurando carta (encabezado, pie de página)");
    }

    @Override
    public void open() {
        System.out.println("Abriendo carta en editor");
    }
}
