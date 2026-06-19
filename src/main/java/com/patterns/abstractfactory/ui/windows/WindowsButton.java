package com.patterns.abstractfactory.ui.windows;

import com.patterns.abstractfactory.ui.Button;

public class WindowsButton implements Button {
    @Override
    public void click() {
        System.out.println("    Click en botón Windows (efecto visual)");
    }

    @Override
    public void render() {
        System.out.println("  [Windows] Botón renderizado con estilo Windows");
    }
}
