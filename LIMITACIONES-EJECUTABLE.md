# Limitaciones del Ejecutable .EXE

## Compatibilidad del Ejecutable

### ✅ Funciona en:
- **Windows 10** (64-bit)
- **Windows 11** (64-bit)
- **Windows 8.1** (64-bit) - probablemente
- **Windows 7** (64-bit) - puede requerir actualizaciones

### ❌ NO funciona en:
- **Linux** (Ubuntu, Debian, Fedora, etc.)
- **macOS** (Mac)
- **Dispositivos móviles** (Android, iOS)
- **Windows 32-bit** (solo 64-bit)
- **Windows XP/Vista** (muy antiguos)

## Razones de las Limitaciones

### 1. **Específico para Windows**
El ejecutable `.exe` creado con `jpackage` es específico para Windows. Para otras plataformas necesitarías:
- **Linux**: Crear un `.deb`, `.rpm`, o `.AppImage`
- **macOS**: Crear un `.dmg` o `.pkg`
- **Android/iOS**: Requeriría reescribir la aplicación completamente

### 2. **Arquitectura del Procesador**
El ejecutable actual es para **x64 (64-bit)**. No funcionará en:
- Sistemas de 32-bit
- Arquitecturas ARM (a menos que se compile específicamente)

### 3. **Dependencias Externas**
Aunque el ejecutable incluye Java Runtime, **aún requiere**:
- **Graphviz** instalado en el sistema destino
- Windows compatible

## Soluciones para Multiplataforma

### Opción 1: Crear Ejecutables para Cada Plataforma

Puedes crear ejecutables específicos para cada sistema operativo:

#### Para Windows (ya hecho):
```powershell
.\crear-ejecutable-exe.ps1
```

#### Para Linux:
```bash
# En un sistema Linux con JDK 14+
jpackage --input target \
  --name AutomatasPila \
  --main-jar automatas-pila-1.0-SNAPSHOT.jar \
  --main-class com.automatas.MainApp \
  --type app-image \
  --dest dist-linux
```

#### Para macOS:
```bash
# En un sistema macOS con JDK 14+
jpackage --input target \
  --name AutomatasPila \
  --main-jar automatas-pila-1.0-SNAPSHOT.jar \
  --main-class com.automatas.MainApp \
  --type dmg \
  --dest dist-mac
```

### Opción 2: Usar JAR Universal (Recomendado para Multiplataforma)

El **JAR** funciona en cualquier sistema con Java instalado:

**Ventajas:**
- ✅ Funciona en Windows, Linux, macOS
- ✅ Un solo archivo para todas las plataformas
- ✅ Más pequeño que el .exe

**Desventajas:**
- ❌ Requiere Java instalado en el sistema destino
- ❌ No es un "ejecutable" nativo (necesita `java -jar`)

**Uso:**
```bash
# En cualquier sistema con Java:
java -jar target/automatas-pila-1.0-SNAPSHOT.jar
```

### Opción 3: Crear Scripts de Inicio

Puedes crear scripts simples para cada plataforma:

**Windows (.bat):**
```batch
@echo off
java -jar automatas-pila-1.0-SNAPSHOT.jar
```

**Linux/macOS (.sh):**
```bash
#!/bin/bash
java -jar automatas-pila-1.0-SNAPSHOT.jar
```

## Recomendaciones

### Para Distribución en Windows:
✅ **Usa el .exe** - Es la mejor opción para usuarios de Windows

### Para Distribución Multiplataforma:
✅ **Usa el JAR** - Funciona en todas las plataformas con Java

### Para Máxima Compatibilidad:
✅ **Proporciona ambos:**
- `.exe` para Windows
- `.jar` para Linux/macOS/otros

## Verificar Compatibilidad

Para verificar en qué sistemas funcionará tu ejecutable:

1. **Arquitectura**: El .exe es para x64 (64-bit)
2. **Sistema Operativo**: Windows 7+ (64-bit)
3. **Dependencias**: Graphviz debe estar instalado

## Nota sobre Graphviz

**IMPORTANTE**: El ejecutable requiere Graphviz instalado en el sistema destino, independientemente de la plataforma. Asegúrate de incluir instrucciones de instalación de Graphviz para cada plataforma.

