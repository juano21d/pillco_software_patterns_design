package com.patterns.strategy;

/**
 * Estrategia sin promoción: precio base
 */
public class NoPromotion implements PromotionStrategy {
    @Override
    public double calculateFinalPrice(double basePrice) {
        return basePrice;
    }

    @Override
    public String getPromotionName() {
        return "Sin promoción";
    }
}
