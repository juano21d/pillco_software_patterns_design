package com.patterns.adapter;

/**
 * Servicio externo del gobierno con interfaz incompatible
 */
public class GovernmentTaxService {
    /**
     * Servicio externo con métodos y firma diferente
     */
    public GovTaxResponse validateId(String id, String country) {
        // Simulación del servicio externo del gobierno
        GovTaxResponse response = new GovTaxResponse();
        response.setValid(id.length() > 5);
        response.setCode(response.isValid() ? "OK" : "INVALID");
        response.setTimestamp(System.currentTimeMillis());
        return response;
    }
    
    public static class GovTaxResponse {
        private boolean valid;
        private String code;
        private long timestamp;
        
        public boolean isValid() { return valid; }
        public void setValid(boolean valid) { this.valid = valid; }
        public String getCode() { return code; }
        public void setCode(String code) { this.code = code; }
        public long getTimestamp() { return timestamp; }
        public void setTimestamp(long timestamp) { this.timestamp = timestamp; }
    }
}
