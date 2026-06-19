package com.patterns.adapter;

/**
 * Patrón Adapter - Adapta el servicio externo a la interfaz interna
 */
public class GovernmentTaxAdapter implements TaxValidator {
    private final GovernmentTaxService governmentService;
    private final String country;
    
    public GovernmentTaxAdapter(String country) {
        this.governmentService = new GovernmentTaxService();
        this.country = country;
    }
    
    @Override
    public boolean validateTaxId(String taxId) {
        GovernmentTaxService.GovTaxResponse response = 
            governmentService.validateId(taxId, country);
        return response.isValid();
    }
    
    @Override
    public String getTaxStatus(String taxId) {
        GovernmentTaxService.GovTaxResponse response = 
            governmentService.validateId(taxId, country);
        return response.getCode();
    }
}
