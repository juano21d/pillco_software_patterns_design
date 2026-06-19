package com.patterns.factorymethod;

public class Resume implements Document {
    @Override
    public void create() {
        System.out.println("Creando nuevo currículum...");
    }

    @Override
    public void configure() {
        System.out.println("Configurando currículum (datos personales, experiencia)");
    }

    @Override
    public void open() {
        System.out.println("Abriendo currículum en editor");
    }
}
