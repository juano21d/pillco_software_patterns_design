package com.patterns.abstractfactory.ui.linux;

import com.patterns.abstractfactory.ui.Button;

public class LinuxButton implements Button {
    @Override
    public void click() {
        System.out.println("    Click en botón Linux (efecto visual)");
    }

    @Override
    public void render() {
        System.out.println("  [Linux] Botón renderizado con estilo Linux (GTK)");
    }
}
