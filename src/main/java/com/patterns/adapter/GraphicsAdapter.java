package com.patterns.adapter;

/**
 * Patrón Adapter - Adapta librería antigua de gráficos a interfaz moderna
 */
public class GraphicsAdapter implements ModernGraphics {
    private final LegacyGraphicsLibrary legacyLib;
    
    public GraphicsAdapter() {
        this.legacyLib = new LegacyGraphicsLibrary();
    }
    
    @Override
    public void render() {
        System.out.println("Adaptando y renderizando con librería antigua");
        legacyLib.drawLine(0, 0, 100, 100);
        legacyLib.drawCircle(50, 50, 25);
    }
}
