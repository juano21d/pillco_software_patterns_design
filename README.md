# Pillco Software Patterns Design

Proyecto que implementa **5 Patrones de Diseño de Software** para resolver **10 Problemas** en Java con Gradle.

## 📚 Patrones Implementados

| #   | Patrón               | Problema                                      | Archivo                                       |
| --- | -------------------- | --------------------------------------------- | --------------------------------------------- |
| 1   | **Singleton**        | Pool de conexiones a base de datos compartido | `DatabaseConnectionPool.java`                 |
| 2   | **Strategy**         | Promociones variables por temporada           | `ShoppingCart.java`, `PromotionStrategy.java` |
| 3   | **Adapter**          | Integrar servicio tributario externo          | `GovernmentTaxAdapter.java`                   |
| 4   | **Abstract Factory** | Desplegar en AWS o Azure sin mezclar          | `CloudProvider.java` + AWS/Azure providers    |
| 5   | **Factory Method**   | Generador de documentos                       | `DocumentEditor.java`                         |
| 7   | **Singleton**        | Registro central de métricas                  | `MetricsRegistry.java`                        |
| 8   | **Adapter**          | Reutilizar librería antigua de gráficos       | `GraphicsAdapter.java`                        |
| 9   | **Factory Method**   | Sistema de logística con transportistas       | `LogisticsCompany.java`                       |
| 10  | **Abstract Factory** | Controles UI nativos por sistema operativo    | `UIFactory.java` + Windows/macOS/Linux        |

---

## 🏗️ Estructura del Proyecto

```
pillco_software_patterns_design/
├── src/
│   ├── main/java/com/patterns/
│   │   ├── Main.java
│   │   ├── singleton/
│   │   │   ├── DatabaseConnectionPool.java
│   │   │   └── MetricsRegistry.java
│   │   ├── strategy/
│   │   │   ├── PromotionStrategy.java
│   │   │   ├── BlackFridayPromotion.java
│   │   │   ├── TwoForOnePromotion.java
│   │   │   ├── NoPromotion.java
│   │   │   └── ShoppingCart.java
│   │   ├── adapter/
│   │   │   ├── TaxValidator.java
│   │   │   ├── GovernmentTaxAdapter.java
│   │   │   ├── GovernmentTaxService.java
│   │   │   ├── ModernGraphics.java
│   │   │   ├── GraphicsAdapter.java
│   │   │   └── LegacyGraphicsLibrary.java
│   │   ├── abstractfactory/
│   │   │   ├── CloudProvider.java
│   │   │   ├── StorageService.java
│   │   │   ├── MessageQueueService.java
│   │   │   ├── DatabaseService.java
│   │   │   ├── aws/
│   │   │   │   ├── AWSProvider.java
│   │   │   │   ├── S3StorageService.java
│   │   │   │   ├── SQSMessageQueueService.java
│   │   │   │   └── RDSDatabase.java
│   │   │   ├── azure/
│   │   │   │   ├── AzureProvider.java
│   │   │   │   ├── AzureBlobStorageService.java
│   │   │   │   ├── ServiceBusMessageQueueService.java
│   │   │   │   └── AzureSQLDatabase.java
│   │   │   └── ui/
│   │   │       ├── Button.java
│   │   │       ├── Checkbox.java
│   │   │       ├── Menu.java
│   │   │       ├── UIFactory.java
│   │   │       ├── CrossPlatformApp.java
│   │   │       ├── windows/
│   │   │       ├── macos/
│   │   │       └── linux/
│   │   ├── factorymethod/
│   │   │   ├── Document.java
│   │   │   ├── Letter.java
│   │   │   ├── Invoice.java
│   │   │   ├── Resume.java
│   │   │   ├── DocumentEditor.java
│   │   │   ├── LetterEditor.java
│   │   │   ├── InvoiceEditor.java
│   │   │   ├── ResumeEditor.java
│   │   │   └── logistics/
│   │   │       ├── Transporter.java
│   │   │       ├── GroundTransporter.java
│   │   │       ├── SeaTransporter.java
│   │   │       ├── AirTransporter.java
│   │   │       └── LogisticsCompany.java
│   └── test/java/
├── build.gradle
├── settings.gradle
└── README.md
```

---

## 🚀 Ejecutar el Proyecto

### Compilar

```bash
gradle build
```

### Ejecutar

```bash
gradle run
```

---

## 📝 Descripción Detallada de Patrones

### 1️⃣ Singleton - Pool de Conexiones

**Propósito:** Garantizar una única instancia de pool de conexiones compartida.

- Thread-safe con double-checked locking
- Todos los módulos utilizan el mismo recurso
- Inicialización costosa ocurre solo una vez

```java
DatabaseConnectionPool pool = DatabaseConnectionPool.getInstance(10, "jdbc:mysql://localhost");
```

### 2️⃣ Strategy - Promociones Variables

**Propósito:** Permitir cambiar el algoritmo de cálculo de promociones sin modificar el checkout.

- `BlackFridayPromotion`: 30% descuento
- `TwoForOnePromotion`: 50% descuento
- `NoPromotion`: Sin descuento
- Fácil añadir nuevas promociones

```java
carrito.setPromotion(new BlackFridayPromotion());
```

### 3️⃣ Adapter - Servicio Tributario

**Propósito:** Adaptar interfaz externa incompatible a nuestra interfaz interna.

- No se modifica el servicio externo del gobierno
- Se crea una capa adaptadora
- Encapsulación de complejidad

```java
TaxValidator validator = new GovernmentTaxAdapter("PERU");
```

### 4️⃣ Abstract Factory - Proveedores Cloud

**Propósito:** Crear familias de objetos relacionados (AWS o Azure) garantizando consistencia.

- **AWS:** S3, SQS, RDS
- **Azure:** Blob Storage, Service Bus, SQL Database
- Imposible mezclar componentes de proveedores

```java
CloudProvider provider = new AWSProvider();
StorageService storage = provider.createStorageService();
```

### 5️⃣ Factory Method - Generador de Documentos

**Propósito:** Crear diferentes tipos de documentos con el mismo flujo.

- Flujo idéntico: crear, configurar, abrir
- Tipos diferentes: Carta, Factura, Currículum
- Cada editor crea su tipo específico

```java
DocumentEditor editor = new InvoiceEditor();
editor.newDocument();
```

### 7️⃣ Singleton - Registro de Métricas

**Propósito:** Punto único de verdad para toda la aplicación.

- Contadores globales
- Timers compartidos
- Acceso centralizado

```java
MetricsRegistry.getInstance().incrementCounter("usuarios");
```

### 8️⃣ Adapter - Librería de Gráficos Antigua

**Propósito:** Reutilizar código legacy con interfaz moderna.

- Librería antigua: `drawLine()`, `drawCircle()`
- Interfaz nueva: `render()`
- Adaptador hace la traducción

```java
ModernGraphics graphics = new GraphicsAdapter();
graphics.render();
```

### 9️⃣ Factory Method - Sistema de Logística

**Propósito:** Seleccionar el transportista correcto según la ruta.

- Transportistas: Terrestre, Marítimo, Aéreo
- Lógica de selección centralizada
- Fácil extensible

```java
LogisticsCompany.shipPackage("PERU-LIMA", "USA-MIAMI");
```

### 🔟 Abstract Factory - UI Multiplataforma

**Propósito:** Crear controles nativos por SO sin mezclar estilos.

- **Windows:** Estilo Windows
- **macOS:** Estilo macOS
- **Linux:** Estilo GTK
- Garantiza consistencia visual por plataforma

```java
UIFactory factory = new WindowsUIFactory();
CrossPlatformApp app = new CrossPlatformApp(factory);
app.buildUI();
```

---

## 📋 Requisitos

- Java 11+
- Gradle 7.0+

---

## 📌 Compilación y Ejecución

```bash
# Compilar
gradle clean build

# Ejecutar
gradle run

# Ver output detallado
gradle run --info
```

---

## 🎓 Aprendizajes Clave

✅ **Singleton** → Control de instancia única  
✅ **Strategy** → Intercambiar algoritmos  
✅ **Adapter** → Integración con código legacy  
✅ **Abstract Factory** → Familias de objetos cohesivas  
✅ **Factory Method** → Creación polimórfica

---

## 👨‍💼 Autor

Pillco - Patrones de Diseño de Software

---

## 📄 Licencia

Este proyecto es de fines educativos.
