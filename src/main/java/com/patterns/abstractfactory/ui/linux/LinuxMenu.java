package com.patterns.abstractfactory.ui.linux;

import com.patterns.abstractfactory.ui.Menu;

public class LinuxMenu implements Menu {
    @Override
    public void addItem(String item) {
        System.out.println("    Agregando item a menú Linux: " + item);
    }

    @Override
    public void render() {
        System.out.println("  [Linux] Menú renderizado con estilo Linux (GTK)");
    }
}
