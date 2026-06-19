package com.patterns.strategy;

/**
 * Carrito de compras que usa Strategy para aplicar promociones
 */
public class ShoppingCart {
    private double totalPrice;
    private PromotionStrategy promotion;
    
    public ShoppingCart() {
        this.totalPrice = 0;
        this.promotion = new NoPromotion();
    }
    
    public void setPromotion(PromotionStrategy promotion) {
        this.promotion = promotion;
        System.out.println("Promoción actualizada a: " + promotion.getPromotionName());
    }
    
    public void addItem(double price) {
        this.totalPrice += price;
    }
    
    public double checkout() {
        double finalPrice = promotion.calculateFinalPrice(totalPrice);
        System.out.println("Precio original: $" + totalPrice);
        System.out.println("Promoción: " + promotion.getPromotionName());
        System.out.println("Precio final: $" + finalPrice);
        return finalPrice;
    }
}
