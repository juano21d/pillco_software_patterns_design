package com.patterns;

import com.patterns.abstractfactory.CloudProvider;
import com.patterns.abstractfactory.DatabaseService;
import com.patterns.abstractfactory.MessageQueueService;
import com.patterns.abstractfactory.StorageService;
import com.patterns.abstractfactory.aws.AWSProvider;
import com.patterns.abstractfactory.azure.AzureProvider;
import com.patterns.abstractfactory.ui.CrossPlatformApp;
import com.patterns.abstractfactory.ui.UIFactory;
import com.patterns.abstractfactory.ui.linux.LinuxUIFactory;
import com.patterns.abstractfactory.ui.macos.MacOSUIFactory;
import com.patterns.abstractfactory.ui.windows.WindowsUIFactory;
import com.patterns.adapter.GovernmentTaxAdapter;
import com.patterns.adapter.GraphicsAdapter;
import com.patterns.adapter.ModernGraphics;
import com.patterns.adapter.TaxValidator;
import com.patterns.factorymethod.DocumentEditor;
import com.patterns.factorymethod.InvoiceEditor;
import com.patterns.factorymethod.LetterEditor;
import com.patterns.factorymethod.ResumeEditor;
import com.patterns.factorymethod.logistics.LogisticsCompany;
import com.patterns.singleton.DatabaseConnectionPool;
import com.patterns.singleton.MetricsRegistry;
import com.patterns.strategy.BlackFridayPromotion;
import com.patterns.strategy.ShoppingCart;
import com.patterns.strategy.TwoForOnePromotion;
import com.patterns.strategy.videogame.AggressiveBehavior;
import com.patterns.strategy.videogame.DefensiveBehavior;
import com.patterns.strategy.videogame.Enemy;
import com.patterns.strategy.videogame.RandomBehavior;
/**
 * Clase Principal - Demostración de 10 Problemas con 5 Patrones
 */
public class Main {
    
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║   DEMOSTRACION DE 10 PROBLEMAS CON 5 PATRONES DE DISEÑO       ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝");
        
        demostrarSingleton();
        demostrarStrategy();
        demostrarVideojuego();
        demostrarAdapter();
        demostrarAbstractFactory();
        demostrarFactoryMethod();
        demostrarMultiplataforma();
        demostrarLogistica();
    }
    
    // ==================== PATRÓN 1 y 7: SINGLETON ====================
    private static void demostrarSingleton() {
        System.out.println("\n┌─ PATRÓN 1 y 7: SINGLETON ─────────────────────────────────────┐");
        
        // Pool de conexiones (Patrón 1)
        DatabaseConnectionPool pool = DatabaseConnectionPool.getInstance(10, "jdbc:mysql://localhost");
        System.out.println("Módulo 1 usando pool: " + pool.getConnection());
        System.out.println("Módulo 2 usando pool: " + pool.getConnection());
        
        // Registro de métricas (Patrón 7)
        MetricsRegistry metrics = MetricsRegistry.getInstance();
        metrics.incrementCounter("usuarios_conectados");
        metrics.incrementCounter("usuarios_conectados");
        metrics.recordTimer("tiempo_query", 150);
        metrics.printMetrics();
        
        System.out.println("└───────────────────────────────────────────────────────────────┘");
    }
    
    // ==================== PATRÓN 2: STRATEGY ====================
    private static void demostrarStrategy() {
        System.out.println("\n┌─ PATRÓN 2: STRATEGY (Promociones) ────────────────────────────┐");
        
        ShoppingCart carrito = new ShoppingCart();
        carrito.addItem(100);
        
        System.out.println("\nSin promoción:");
        carrito.checkout();
        
        System.out.println("\nCambiando a Black Friday:");
        carrito.setPromotion(new BlackFridayPromotion());
        carrito.checkout();
        
        System.out.println("\nCambiando a 2x1:");
        carrito.setPromotion(new TwoForOnePromotion());
        carrito.checkout();
        
        System.out.println("└───────────────────────────────────────────────────────────────┘");
    }
    
    // ==================== PATRÓN 6: STRATEGY (Videojuego) ====================
    private static void demostrarVideojuego() {
        System.out.println("\n┌─ PATRÓN 6: STRATEGY (Comportamiento de Enemigos) ─────────────┐");

        Enemy goblin = new Enemy("Goblin", new AggressiveBehavior());
        Enemy troll  = new Enemy("Troll",  new DefensiveBehavior());

        System.out.println("\nEstado inicial de la partida:");
        goblin.act();
        troll.act();

        System.out.println("\nCambiando comportamientos en tiempo de ejecución:");
        goblin.setBehavior(new DefensiveBehavior());
        troll.setBehavior(new RandomBehavior());

        goblin.act();
        troll.act();

        System.out.println("└───────────────────────────────────────────────────────────────┘");
    }

    // ==================== PATRÓN 3 y 8: ADAPTER ====================
    private static void demostrarAdapter() {
        System.out.println("\n┌─ PATRÓN 3 y 8: ADAPTER ──────────────────────────────────────┐");
        
        // Adapter para servicio tributario
        System.out.println("\nAdaptador de Servicio Tributario:");
        TaxValidator taxValidator = new GovernmentTaxAdapter("PERU");
        boolean valid = taxValidator.validateTaxId("20123456789");
        System.out.println("Validación de RUC: " + valid);
        System.out.println("Estado: " + taxValidator.getTaxStatus("20123456789"));
        
        // Adapter para librería de gráficos
        System.out.println("\nAdaptador de Librería de Gráficos:");
        ModernGraphics graphics = new GraphicsAdapter();
        graphics.render();
        
        System.out.println("└───────────────────────────────────────────────────────────────┘");
    }
    
    // ==================== PATRÓN 4: ABSTRACT FACTORY ====================
    private static void demostrarAbstractFactory() {
        System.out.println("\n┌─ PATRÓN 4: ABSTRACT FACTORY (Proveedores Cloud) ──────────────┐");
        
        // Desplegar en AWS
        System.out.println("\nDeployment en AWS:");
        CloudProvider awsProvider = new AWSProvider();
        usarProveedor(awsProvider);
        
        // Desplegar en Azure
        System.out.println("\nDeployment en Azure:");
        CloudProvider azureProvider = new AzureProvider();
        usarProveedor(azureProvider);
        
        System.out.println("└───────────────────────────────────────────────────────────────┘");
    }
    
    private static void usarProveedor(CloudProvider provider) {
        System.out.println("Usando proveedor: " + provider.getProviderName());
        
        StorageService storage = provider.createStorageService();
        storage.upload("datos.zip");
        storage.download("datos.zip");
        
        MessageQueueService queue = provider.createMessageQueueService();
        queue.sendMessage("Mensaje importante");
        
        DatabaseService db = provider.createDatabaseService();
        db.connect();
        db.query("SELECT * FROM usuarios");
        db.disconnect();
    }
    
    // ==================== PATRÓN 5: FACTORY METHOD ====================
    private static void demostrarFactoryMethod() {
        System.out.println("\n┌─ PATRÓN 5: FACTORY METHOD (Generador de Documentos) ─────────┐");
        
        DocumentEditor[] editores = {
            new LetterEditor(),
            new InvoiceEditor(),
            new ResumeEditor()
        };
        
        for (DocumentEditor editor : editores) {
            editor.newDocument();
            System.out.println();
        }
        
        System.out.println("└───────────────────────────────────────────────────────────────┘");
    }
    
    // ==================== PATRÓN 10: ABSTRACT FACTORY (Multiplataforma) ====================
    private static void demostrarMultiplataforma() {
        System.out.println("\n┌─ PATRÓN 10: ABSTRACT FACTORY (UI Multiplataforma) ────────────┐");
        
        UIFactory[] factories = {
            new WindowsUIFactory(),
            new MacOSUIFactory(),
            new LinuxUIFactory()
        };
        
        for (UIFactory factory : factories) {
            CrossPlatformApp app = new CrossPlatformApp(factory);
            app.buildUI();
        }
        
        System.out.println("└───────────────────────────────────────────────────────────────┘");
    }
    
    // ==================== PATRÓN 9: FACTORY METHOD (Logística) ====================
    private static void demostrarLogistica() {
        System.out.println("\n┌─ PATRÓN 9: FACTORY METHOD (Sistema de Logística) ──────────────┐");
        
        LogisticsCompany logistica = new LogisticsCompany();
        
        logistica.shipPackage("PERU-LIMA", "PERU-AREQUIPA");
        logistica.shipPackage("PERU-PUERTO-CALLAO", "BRASIL-SANTOS");
        logistica.shipPackage("PERU-LIMA", "USA-MIAMI");
        
        System.out.println("└───────────────────────────────────────────────────────────────┘");
    }
}
