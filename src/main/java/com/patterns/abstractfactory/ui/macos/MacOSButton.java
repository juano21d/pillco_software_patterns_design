package com.patterns.abstractfactory.ui.macos;

import com.patterns.abstractfactory.ui.Button;

public class MacOSButton implements Button {
    @Override
    public void click() {
        System.out.println("    Click en botón macOS (efecto visual)");
    }

    @Override
    public void render() {
        System.out.println("  [macOS] Botón renderizado con estilo macOS");
    }
}
