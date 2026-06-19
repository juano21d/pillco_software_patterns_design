package com.patterns.adapter;

/**
 * Interfaz propia de facturación
 */
public interface TaxValidator {
    boolean validateTaxId(String taxId);
    String getTaxStatus(String taxId);
}
