package com.patterns.abstractfactory.ui.windows;

import com.patterns.abstractfactory.ui.Menu;

public class WindowsMenu implements Menu {
    @Override
    public void addItem(String item) {
        System.out.println("    Agregando item a menú Windows: " + item);
    }

    @Override
    public void render() {
        System.out.println("  [Windows] Menú renderizado con estilo Windows");
    }
}
