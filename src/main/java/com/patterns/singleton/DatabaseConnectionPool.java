package com.patterns.singleton;

/**
 * Patrón Singleton - Pool de Conexiones a Base de Datos
 * Garantiza una única instancia del pool de conexiones compartido
 */
public class DatabaseConnectionPool {
    private static volatile DatabaseConnectionPool instance;
    private static final Object lock = new Object();
    
    private final int poolSize;
    private final String connectionString;
    
    private DatabaseConnectionPool(int poolSize, String connectionString) {
        this.poolSize = poolSize;
        this.connectionString = connectionString;
        initializeConnections();
    }
    
    /**
     * Obtiene la única instancia del pool (Thread-safe)
     */
    public static DatabaseConnectionPool getInstance(int poolSize, String connectionString) {
        if (instance == null) {
            synchronized (lock) {
                if (instance == null) {
                    instance = new DatabaseConnectionPool(poolSize, connectionString);
                }
            }
        }
        return instance;
    }
    
    public static DatabaseConnectionPool getInstance() {
        if (instance == null) {
            throw new IllegalStateException("DatabaseConnectionPool no inicializado");
        }
        return instance;
    }
    
    private void initializeConnections() {
        System.out.println("Inicializando pool con " + poolSize + " conexiones");
        System.out.println("Conexión a: " + connectionString);
    }
    
    public String getConnection() {
        return "Conexión desde pool de " + poolSize + " conexiones";
    }
    
    public int getPoolSize() {
        return poolSize;
    }
    
    public void closeAll() {
        System.out.println("Cerrando todas las conexiones del pool");
    }
}
