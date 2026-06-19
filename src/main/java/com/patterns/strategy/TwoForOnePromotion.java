package com.patterns.strategy;

/**
 * Estrategia 2x1: Compra dos productos, paga solo uno
 */
public class TwoForOnePromotion implements PromotionStrategy {
    @Override
    public double calculateFinalPrice(double basePrice) {
        return basePrice * 0.5; // Paga 50%
    }

    @Override
    public String getPromotionName() {
        return "2x1 (50% descuento)";
    }
}
