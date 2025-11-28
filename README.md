# Generador de Autómatas de Pila

Aplicación Java para generar y visualizar autómatas de pila (PDA) con integración de Graphviz. Permite definir lenguajes mediante símbolos y restricciones matemáticas, generar automáticamente el autómata correspondiente, visualizarlo gráficamente y simular cadenas para verificar su pertenencia al lenguaje.

## Características

- ✅ **Generación automática** de autómatas de pila a partir de descripciones de lenguajes
- ✅ **Visualización gráfica** de diagramas usando Graphviz
- ✅ **Simulación de cadenas** para verificar pertenencia al lenguaje
- ✅ **Interfaz gráfica intuitiva** con pestañas organizadas
- ✅ **Soporte para múltiples pilas**
- ✅ **Validación de restricciones** matemáticas (n > 0, m = 2n, etc.)
- ✅ **Ejemplos predefinidos** para facilitar el aprendizaje

## Requisitos

### Para Desarrollo
- **Java JDK 11** o superior
- **Maven** (opcional, para compilar desde línea de comandos)
- **NetBeans IDE** (recomendado) o cualquier IDE que soporte proyectos Maven

### Para Ejecución
- **Java JRE 11** o superior (incluido en el ejecutable .exe)
- **Graphviz** instalado en el sistema:
  - **Windows**: Descargar desde [graphviz.org](https://graphviz.org/download/) o usar `winget install graphviz`
  - **Linux**: `sudo apt-get install graphviz` (Ubuntu/Debian) o equivalente
  - **macOS**: `brew install graphviz`

## Estructura del Proyecto

```
Automatas-pila/
├── src/
│   └── main/
│       └── java/
│           ├── com/automatas/
│           │   └── MainApp.java          # Punto de entrada
│           ├── Control/
│           │   └── MainController.java   # Controlador principal
│           ├── Modelo/
│           │   ├── PDA.java              # Modelo del autómata
│           │   ├── GeneradorPDA.java     # Generación de autómatas
│           │   ├── SimuladorPDA.java     # Simulación de cadenas
│           │   └── ...                   # Otros modelos
│           └── Vista/
│               ├── MainView.java         # Interfaz principal
│               └── AutomataPanel.java    # Visualización del diagrama
├── nbproject/          # Configuración de NetBeans
├── pom.xml            # Configuración Maven
├── target/            # Archivos compilados (generado)
├── dist-exe/          # Ejecutables generados (opcional)
└── README.md
```

## Instalación y Uso

### Opción 1: Abrir en NetBeans (Recomendado para Desarrollo)

1. Abre **NetBeans IDE**
2. Selecciona **File → Open Project**
3. Navega a la carpeta `Automatas-pila`
4. Selecciona el proyecto y haz clic en **Open Project**
5. NetBeans reconocerá automáticamente el proyecto Maven y descargará las dependencias
6. Una vez descargadas las dependencias, haz clic derecho en el proyecto → **Run**

### Opción 2: Compilar y Ejecutar desde Línea de Comandos

Si tienes Maven instalado:

```bash
# Compilar el proyecto
mvn clean compile

# Ejecutar la aplicación
mvn exec:java

# O crear un JAR ejecutable
mvn clean package
java -jar target/automatas-pila-1.0-SNAPSHOT.jar
```

### Opción 3: Usar el Ejecutable .EXE (Solo Windows)

Si ya tienes el ejecutable generado:

1. Ve a la carpeta `dist-exe/AutomatasPila/`
2. Ejecuta `AutomatasPila.exe`

**Para generar el ejecutable:**
```powershell
# Configurar variables de entorno (solo la primera vez)
.\configurar-java-env.ps1

# Generar el ejecutable
.\crear-ejecutable-exe.ps1
```

El ejecutable estará en `dist-exe/AutomatasPila/AutomatasPila.exe`

## Crear Ejecutables

### Crear JAR Ejecutable

```powershell
# Usando el script PowerShell
.\crear-ejecutable.ps1

# O usando Maven
mvn clean package
```

El JAR estará en `target/automatas-pila-1.0-SNAPSHOT.jar`

### Crear Ejecutable .EXE (Windows)

**Requisitos:**
- Java JDK 14+ (incluye jpackage)
- Variables de entorno configuradas

**Pasos:**

1. **Configurar variables de entorno** (solo la primera vez):
   ```powershell
   .\configurar-java-env.ps1
   ```
   Este script detecta Java automáticamente y configura JAVA_HOME y PATH.

2. **Generar el ejecutable:**
   ```powershell
   .\crear-ejecutable-exe.ps1
   ```

3. **El ejecutable estará en:**
   - `dist-exe/AutomatasPila/AutomatasPila.exe`

**Nota:** El ejecutable .exe es independiente e incluye Java Runtime, por lo que no requiere Java instalado en el sistema destino. Sin embargo, **sí requiere Graphviz instalado**.

Para más detalles, consulta:
- `INSTRUCCIONES-EXE.md` - Instrucciones detalladas para crear ejecutables
- `LIMITACIONES-EJECUTABLE.md` - Limitaciones y compatibilidad del ejecutable

## Limitaciones del Programa

### Limitaciones de Símbolos
- **Máximo 3 símbolos** por lenguaje (a, b, c)
- Los símbolos deben ser caracteres únicos

### Limitaciones de Restricciones
- **No soporta expresiones fraccionarias** (ej: n/2, m/3)
- Soporta expresiones como: `n > 0`, `m = 2n`, `n >= 1`, `p = n+2`, `m = 3n`
- Operadores soportados: `=`, `>`, `>=`
- Variables soportadas: letras minúsculas (n, m, p, etc.)

### Limitaciones de Visualización
- Requiere **Graphviz instalado** en el sistema
- Los diagramas se generan como imágenes estáticas

### Limitaciones del Ejecutable
- El `.exe` solo funciona en **Windows 64-bit** (Windows 7+)
- Para Linux/macOS, usar el JAR: `java -jar target/automatas-pila-1.0-SNAPSHOT.jar`

## Guía de Uso

Esta sección explica paso a paso cómo usar la aplicación para generar y trabajar con autómatas de pila.

### Paso 1: Iniciar la Aplicación

1. Ejecuta la aplicación (desde NetBeans, JAR o .exe)
2. Se abrirá la ventana principal con varias pestañas:
   - **Definición**: Para definir el lenguaje
   - **Diagrama**: Para visualizar el autómata
   - **Transiciones**: Para ver la tabla de transiciones
   - **Simulación**: Para probar cadenas

### Paso 2: Definir un Lenguaje

Tienes dos opciones: crear un lenguaje desde cero o cargar un ejemplo predefinido.

#### Opción A: Cargar un Ejemplo Predefinido (Recomendado para empezar)

1. En la pestaña **"Definición"**, localiza la sección **"Ejemplos de Autómatas"**
2. Selecciona un ejemplo del menú desplegable:
   - **Demo 1**: `a^n b^m donde n>0, m=2n` (lenguaje con 2 símbolos)
   - **Demo 2**: `a^n b^m c^p donde n>=0, m>n, p=n` (lenguaje con 3 símbolos)
3. Haz clic en el botón **"Cargar Ejemplo"**
4. Los símbolos y restricciones se llenarán automáticamente
5. Haz clic en **"Generar Autómata"** (botón verde grande en la parte inferior)

#### Opción B: Crear un Lenguaje desde Cero

1. **Agregar Símbolos:**
   - Haz clic en el botón **"Agregar Símbolo"**
   - Se agregará un panel para cada símbolo (máximo 3 símbolos: a, b, c)
   - Cada símbolo se asocia automáticamente con una variable (n, m, p respectivamente)
   - Puedes eliminar un símbolo haciendo clic en el botón **"Eliminar"** de su panel

2. **Definir Restricciones:**
   - En la sección **"Restricciones"**, cada restricción tiene tres campos:
     - **Variable**: Selecciona la variable (n, m, o p)
     - **Operador**: Elige entre `=`, `>`, o `>=`
     - **Expresión**: Ingresa la expresión del lado derecho
   
   **Ejemplos de expresiones válidas:**
   - `0` (número constante)
   - `2n` (multiplicación: 2 veces n)
   - `n+2` (suma: n más 2)
   - `n-1` (resta: n menos 1)
   - `3m` (multiplicación: 3 veces m)
   
   **Ejemplos de restricciones válidas:**
   - `n > 0` (n debe ser mayor que 0)
   - `m = 2n` (m debe ser igual al doble de n)
   - `n >= 1` (n debe ser mayor o igual a 1)
   - `p = n+2` (p debe ser igual a n más 2)

3. **Agregar más restricciones (opcional):**
   - Puedes agregar múltiples restricciones para el mismo lenguaje
   - Cada restricción se evalúa independientemente

4. **Generar el Autómata:**
   - Una vez definidos los símbolos y restricciones, haz clic en el botón **"Generar Autómata"** (botón verde grande)
   - Si hay errores, aparecerán mensajes de advertencia en rojo
   - Si todo está correcto, el autómata se generará automáticamente

### Paso 3: Visualizar el Diagrama

1. Haz clic en la pestaña **"Diagrama"**
2. Verás una representación gráfica del autómata generado:
   - **Estados**: Representados como círculos o elipses
   - **Estado inicial**: Marcado con una flecha entrante
   - **Estados de aceptación**: Marcados con doble círculo
   - **Transiciones**: Flechas etiquetadas con la información de la transición
3. Puedes hacer scroll y zoom para ver mejor el diagrama
4. El diagrama se actualiza automáticamente cada vez que generas un nuevo autómata

**Nota:** Si el diagrama no aparece, verifica que Graphviz esté instalado correctamente.

### Paso 4: Ver las Transiciones

1. Haz clic en la pestaña **"Transiciones"**
2. Verás una tabla con todas las transiciones del autómata
3. Cada fila muestra:
   - **Pila**: Nombre de la pila utilizada
   - **Símbolo**: Símbolo de entrada (o ε para transición vacía)
   - **Tope**: Símbolo en el tope de la pila
   - **Estado**: Estado destino de la transición
   - **Operación**: Operación realizada en la pila (push/pop)

Esta tabla es útil para entender cómo funciona el autómata paso a paso.

### Paso 5: Simular Cadenas

1. Haz clic en la pestaña **"Simulación"**
2. En el campo **"Cadena de prueba"**, ingresa la cadena que deseas verificar
   - Ejemplo: `aabb`, `abbb`, `abc`, etc.
3. Haz clic en el botón **"Simular"**
4. El resultado aparecerá en el área de texto inferior, mostrando:
   - **Cadena**: La cadena ingresada
   - **Longitud**: Número de símbolos en la cadena
   - **Resultado**: Si la cadena es **VÁLIDA** o **NO VÁLIDA**

**Ejemplo de simulación:**
- Para el lenguaje `a^n b^m donde n>0, m=2n`:
  - `aabb` → **VÁLIDA** (n=1, m=2, y m=2n ✓)
  - `ab` → **NO VÁLIDA** (n=1, m=1, pero m≠2n ✗)
  - `aabbbb` → **VÁLIDA** (n=1, m=4, pero m≠2n ✗) → Espera, esto sería NO VÁLIDA
  - `aaabbbbbb` → **NO VÁLIDA** (n=2, m=5, pero m≠2n ✗)

### Ejemplos Prácticos

#### Ejemplo 1: Lenguaje Simple
**Objetivo:** Crear el lenguaje `a^n b^m donde n>0, m=2n`

1. Cargar el ejemplo "Demo 1" o crear manualmente:
   - Agregar símbolo `a` (variable n)
   - Agregar símbolo `b` (variable m)
   - Restricción: `n > 0`
   - Restricción: `m = 2n`
2. Generar autómata
3. Visualizar diagrama
4. Probar cadenas:
   - `aabb` → Válida
   - `ab` → No válida
   - `aaabbbbbb` → Válida (n=2, m=6, m=2n ✓)

#### Ejemplo 2: Lenguaje con Tres Símbolos
**Objetivo:** Crear el lenguaje `a^n b^m c^p donde n>=0, m>n, p=n`

1. Cargar el ejemplo "Demo 2" o crear manualmente:
   - Agregar símbolo `a` (variable n)
   - Agregar símbolo `b` (variable m)
   - Agregar símbolo `c` (variable p)
   - Restricción: `n >= 0`
   - Restricción: `m > n`
   - Restricción: `p = n`
2. Generar autómata
3. Visualizar diagrama
4. Probar cadenas:
   - `abbc` → Válida (n=1, m=2, p=1; m>n ✓, p=n ✓)
   - `abc` → No válida (n=1, m=1, p=1; m no es > n ✗)
   - `bbcc` → No válida (n=0, m=2, p=2; p≠n ✗)

### Consejos y Mejores Prácticas

1. **Empieza con ejemplos**: Usa los ejemplos predefinidos para familiarizarte con la interfaz
2. **Verifica las restricciones**: Asegúrate de que las restricciones sean lógicamente consistentes
3. **Prueba múltiples cadenas**: Simula varias cadenas para entender mejor el lenguaje
4. **Revisa el diagrama**: El diagrama visual ayuda a entender la estructura del autómata
5. **Consulta la tabla de transiciones**: Útil para entender el funcionamiento detallado

### Limitaciones a Tener en Cuenta

- **Máximo 3 símbolos**: Solo puedes usar a, b, c
- **No fracciones**: No puedes usar expresiones como `n/2` o `m/3`
- **Operadores limitados**: Solo `=`, `>`, `>=`
- **Variables simples**: Solo letras minúsculas (n, m, p)

## Solución de Problemas

### Error: "Graphviz no encontrado"
- Verifica que Graphviz esté instalado: `dot -V` en la terminal
- Asegúrate de que Graphviz esté en el PATH del sistema
- Reinicia la aplicación después de instalar Graphviz

### Error: "Dependencias no encontradas"
- En NetBeans: Click derecho en el proyecto → **Reload Project**
- O ejecuta: `mvn clean install` en la terminal
- Asegúrate de tener conexión a Internet para descargar las dependencias

### El proyecto no se abre en NetBeans
- Asegúrate de tener NetBeans con soporte Maven instalado
- Verifica que el archivo `pom.xml` esté en la raíz del proyecto
- Intenta actualizar NetBeans a la última versión

### El ejecutable .exe no funciona
- Verifica que estés en Windows 64-bit
- Asegúrate de que Graphviz esté instalado
- Consulta `LIMITACIONES-EJECUTABLE.md` para más detalles

### jpackage no encontrado
- Ejecuta `.\configurar-java-env.ps1` para configurar las variables de entorno
- Asegúrate de tener JDK completo (no solo JRE)
- Verifica que Java 14+ esté instalado

## Documentación Adicional

- `DOCUMENTACION.md` - Documentación técnica completa del proyecto
- `INSTRUCCIONES-EXE.md` - Guía detallada para crear ejecutables
- `LIMITACIONES-EJECUTABLE.md` - Limitaciones y compatibilidad

## Tecnologías Utilizadas

- **Java 11**: Lenguaje de programación
- **Java Swing**: Interfaz gráfica de usuario
- **Graphviz Java API**: Visualización de diagramas
- **Maven**: Gestión de dependencias y construcción
- **SLF4J**: Sistema de logging

## Licencia

Este proyecto es de uso educativo.

## Autor

Proyecto desarrollado para la materia de Teoría de la Computación.
