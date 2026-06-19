package com.patterns.abstractfactory.ui;

/**
 * Aplicación multiplataforma que usa Abstract Factory
 */
public class CrossPlatformApp {
    private final UIFactory factory;
    
    public CrossPlatformApp(UIFactory factory) {
        this.factory = factory;
    }
    
    public void buildUI() {
        System.out.println("\nConstruyendo interfaz para " + factory.getOSName());
        
        Button button = factory.createButton();
        button.render();
        
        Checkbox checkbox = factory.createCheckbox();
        checkbox.render();
        
        Menu menu = factory.createMenu();
        menu.addItem("Archivo");
        menu.addItem("Editar");
        menu.addItem("Ver");
        menu.render();
    }
}
