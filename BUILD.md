# Instrucciones de Compilación y Ejecución

## Requisitos Mínimos

- Java 11 o superior
- PowerShell (en Windows) o Terminal (Linux/macOS)

## Paso 1: Compilar el Proyecto

### Opción A: PowerShell (Windows)

```powershell
cd c:\Users\cuenc\OneDrive\Desktop\pillco_software_patterns_design

# Crear directorio de salida
mkdir -Force build/classes | Out-Null

# Obtener todos los archivos .java y compilar
$srcDir = 'src\main\java'
$outDir = 'build\classes'
$allFiles = (Get-ChildItem -Path "$srcDir\com\patterns" -Filter *.java -Recurse -File).FullName
javac -d $outDir -sourcepath $srcDir $allFiles
```

### Opción B: Terminal Linux/macOS

```bash
cd pillco_software_patterns_design

mkdir -p build/classes

javac -d build/classes -sourcepath src/main/java $(find src/main/java/com/patterns -name "*.java")
```

## Paso 2: Ejecutar la Aplicación

### Windows PowerShell

```powershell
cd pillco_software_patterns_design
java -cp build/classes com.patterns.Main
```

### Linux/macOS Terminal

```bash
cd pillco_software_patterns_design
java -cp build/classes com.patterns.Main
```

## Verificación de Salida

La ejecución debe mostrar:

```
╔════════════════════════════════════════════════════════════════╗
║     DEMOSTRACION DE 10 PATRONES DE DISEÑO DE SOFTWARE          ║
╚════════════════════════════════════════════════════════════════╝

┌─ PATRÓN 1 y 7: SINGLETON ─────────────────────────────────────┐
[Output del Patrón 1 y 7]
└───────────────────────────────────────────────────────────────┘

[Resto de patrones...]
```

## Solución de Problemas

### Error: "javac: command not found"

**Solución:** Agregar Java al PATH o usar la ruta completa:

```powershell
# Windows PowerShell
$env:Path += ";C:\Program Files\Java\jdk-23\bin"
```

### Error: "Invalid filename"

**Solución:** Asegurarse de compilar desde el directorio correcto:

```powershell
cd "c:\Users\cuenc\OneDrive\Desktop\pillco_software_patterns_design"
```

### Error: "Archivo no encontrado"

**Solución:** Verificar estructura de directorios:

```
pillco_software_patterns_design/
├── build/classes/     (se crea al compilar)
├── src/
│   └── main/java/
│       └── com/patterns/
└── build.gradle / settings.gradle
```

## Compilación Alternativa con Gradle

Si tienes Gradle instalado:

```bash
gradle build
gradle run
```

## Limpieza de Compilaciones Anteriores

```powershell
# PowerShell
Remove-Item -Recurse -Force build/ -ErrorAction SilentlyContinue

# Linux/macOS
rm -rf build/
```

## Estructura Esperada Después de Compilar

```
build/
└── classes/
    └── com/patterns/
        ├── Main.class
        ├── singleton/
        │   ├── DatabaseConnectionPool.class
        │   └── MetricsRegistry.class
        ├── strategy/
        ├── adapter/
        ├── abstractfactory/
        ├── factorymethod/
        └── state/
```

## Documentación

- **README.md** - Información general del proyecto
- **ANALISIS_PATRONES.md** - Análisis detallado de cada patrón
- **BUILD.md** - Este archivo (instrucciones de compilación)

---

## Verificación Rápida

```powershell
# Contar archivos .java
(Get-ChildItem -Path src/main/java -Filter *.java -Recurse).Count
# Debe mostrar: 59 archivos

# Verificar clases compiladas
(Get-ChildItem -Path build/classes -Filter *.class -Recurse).Count
# Debe mostrar el mismo número
```

---

**Proyecto completado exitosamente** ✅
