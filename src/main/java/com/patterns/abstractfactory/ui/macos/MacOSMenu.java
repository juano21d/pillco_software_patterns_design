package com.patterns.abstractfactory.ui.macos;

import com.patterns.abstractfactory.ui.Menu;

public class MacOSMenu implements Menu {
    @Override
    public void addItem(String item) {
        System.out.println("    Agregando item a menú macOS: " + item);
    }

    @Override
    public void render() {
        System.out.println("  [macOS] Menú renderizado con estilo macOS");
    }
}
