package com.patterns.singleton;

import java.util.HashMap;
import java.util.Map;

/**
 * Patrón Singleton - Registro Central de Métricas
 * Único punto de verdad para contadores y tiempos de toda la aplicación
 */
public class MetricsRegistry {
    private static volatile MetricsRegistry instance;
    private static final Object lock = new Object();
    
    private final Map<String, Long> counters = new HashMap<>();
    private final Map<String, Long> timers = new HashMap<>();
    
    private MetricsRegistry() {
        System.out.println("Registro de métricas inicializado");
    }
    
    /**
     * Obtiene la única instancia (Thread-safe)
     */
    public static MetricsRegistry getInstance() {
        if (instance == null) {
            synchronized (lock) {
                if (instance == null) {
                    instance = new MetricsRegistry();
                }
            }
        }
        return instance;
    }
    
    public void incrementCounter(String metricName) {
        counters.put(metricName, counters.getOrDefault(metricName, 0L) + 1);
    }
    
    public void recordTimer(String timerName, long milliseconds) {
        timers.put(timerName, milliseconds);
    }
    
    public long getCounter(String metricName) {
        return counters.getOrDefault(metricName, 0L);
    }
    
    public long getTimer(String timerName) {
        return timers.getOrDefault(timerName, 0L);
    }
    
    public void printMetrics() {
        System.out.println("\n=== MÉTRICAS REGISTRADAS ===");
        System.out.println("Contadores: " + counters);
        System.out.println("Timers: " + timers);
    }
}
