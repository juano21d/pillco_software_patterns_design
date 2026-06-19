package com.patterns.strategy;

/**
 * Patrón Strategy - Cálculo de Precio con Promociones
 * Permite cambiar el algoritmo de promoción sin reescribir el checkout
 */
public interface PromotionStrategy {
    double calculateFinalPrice(double basePrice);
    String getPromotionName();
}
