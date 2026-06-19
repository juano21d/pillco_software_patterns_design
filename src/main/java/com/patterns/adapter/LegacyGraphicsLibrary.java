package com.patterns.adapter;

/**
 * Librería antigua de gráficos que NO puede ser modificada
 */
public class LegacyGraphicsLibrary {
    public void drawLine(int x1, int y1, int x2, int y2) {
        System.out.println("  [Librería antigua] Dibujando línea de (" + x1 + "," + y1 + 
                         ") a (" + x2 + "," + y2 + ")");
    }
    
    public void drawCircle(int centerX, int centerY, int radius) {
        System.out.println("  [Librería antigua] Dibujando círculo en (" + centerX + 
                         "," + centerY + ") con radio " + radius);
    }
}
