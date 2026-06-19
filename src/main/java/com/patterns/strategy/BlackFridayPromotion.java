package com.patterns.strategy;

/**
 * Estrategia de Black Friday: 30% de descuento
 */
public class BlackFridayPromotion implements PromotionStrategy {
    @Override
    public double calculateFinalPrice(double basePrice) {
        return basePrice * 0.7; // 30% descuento
    }

    @Override
    public String getPromotionName() {
        return "Black Friday (-30%)";
    }
}
