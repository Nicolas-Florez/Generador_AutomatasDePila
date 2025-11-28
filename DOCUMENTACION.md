# Documentación del Proyecto: Generador de Autómatas de Pila

## 1. Introducción

Este proyecto consiste en el desarrollo de una aplicación Java que permite generar, visualizar y simular autómatas de pila (Pushdown Automata - PDA) de forma automática. La aplicación proporciona una interfaz gráfica de usuario (GUI) intuitiva que facilita la definición de lenguajes formales mediante símbolos y restricciones, generando automáticamente el autómata de pila correspondiente y permitiendo su visualización mediante diagramas generados con Graphviz.

Los autómatas de pila son máquinas abstractas fundamentales en la teoría de la computación, capaces de reconocer lenguajes libres de contexto. Este proyecto implementa un generador automático que construye PDAs a partir de descripciones de lenguajes formales, simplificando significativamente el proceso de diseño y análisis de estos autómatas.

## 2. Objetivos

### 2.1 Objetivo General

Desarrollar una herramienta software que permita generar automáticamente autómatas de pila a partir de la especificación de lenguajes formales, facilitando su visualización y simulación.

### 2.2 Objetivos Específicos

- Implementar un generador automático de autómatas de pila que construya la estructura del PDA a partir de símbolos y restricciones definidas por el usuario.
- Proporcionar una interfaz gráfica de usuario que permita definir lenguajes formales de manera intuitiva.
- Integrar visualización de diagramas de autómatas utilizando la biblioteca Graphviz.
- Implementar un simulador que permita verificar si una cadena pertenece al lenguaje reconocido por el autómata generado.
- Validar restricciones sobre las relaciones entre símbolos del lenguaje (por ejemplo, n>0, m=2n).

## 3. Características Principales

### 3.1 Generación Automática de Autómatas

El sistema genera automáticamente autómatas de pila a partir de:
- **Símbolos del lenguaje**: El usuario define los símbolos terminales del lenguaje (máximo 3 símbolos: a, b, c).
- **Variables asociadas**: Cada símbolo se asocia con una variable (n, m, p) que representa su cantidad de ocurrencias.
- **Restricciones**: Se pueden definir relaciones entre las variables mediante operadores de comparación (=, >, >=).

### 3.2 Visualización de Diagramas

La aplicación genera diagramas visuales de los autómatas utilizando Graphviz, mostrando:
- Estados del autómata (normales y de aceptación).
- Transiciones entre estados con sus etiquetas.
- Estado inicial marcado con una flecha especial.
- Estados de aceptación representados con doble círculo.

### 3.3 Simulación de Cadenas

El simulador permite:
- Ingresar cadenas de prueba para verificar su pertenencia al lenguaje.
- Validar automáticamente las restricciones definidas sobre las variables.
- Mostrar el resultado de aceptación o rechazo de la cadena.

### 3.4 Ejemplos Predefinidos

La aplicación incluye ejemplos de autómatas predefinidos que demuestran diferentes tipos de lenguajes:
- **Demo 1**: Lenguaje a^n b^m donde n>0 y m=2n
- **Demo 2**: Lenguaje a^n b^m c^p donde n>=0, m>n, p=n

## 4. Limitaciones del Sistema

### 4.1 Limitación en el Número de Símbolos

**Limitación**: El sistema acepta únicamente un máximo de **3 símbolos** (a, b, c) para definir el lenguaje.

**Justificación**: Esta limitación fue implementada para mantener la complejidad del generador en un nivel manejable y evitar la generación de autómatas excesivamente grandes que dificultarían su visualización y comprensión.

**Impacto**: Lenguajes con más de 3 símbolos terminales no pueden ser procesados directamente por el sistema. Para lenguajes más complejos, sería necesario extender la implementación del generador.

### 4.2 Limitación en Expresiones de Restricciones

**Limitación**: Las expresiones en las restricciones deben ser **no fraccionarias** y seguir formatos específicos.

**Expresiones soportadas**:
- Números enteros: `0`, `5`, `10`
- Variables simples: `n`, `m`, `p`
- Multiplicación de variable por constante: `2n`, `3m`, `5p`
- Suma de variable y constante: `n+2`, `m+5`
- Resta de variable y constante: `n-2`, `m-3`

**Expresiones NO soportadas**:
- Fracciones: `n/2`, `m/3`
- Expresiones complejas: `2n+3m`, `n*m`, `n^2`
- Operaciones con múltiples variables: `n+m`, `n-m`
- Funciones: `log(n)`, `sqrt(m)`

**Justificación**: El evaluador de expresiones implementado utiliza patrones simples de reconocimiento que facilitan la validación pero limitan la expresividad. Implementar un parser completo de expresiones matemáticas aumentaría significativamente la complejidad del sistema.

### 4.3 Operadores de Comparación Limitados

**Limitación**: Solo se soportan tres operadores de comparación: `=`, `>`, `>=`.

**Operadores NO soportados**:
- `<` (menor que)
- `<=` (menor o igual que)
- `!=` (diferente de)

**Justificación**: Los operadores implementados cubren los casos más comunes en la definición de lenguajes formales. La adición de más operadores requeriría modificar la lógica de validación en el simulador.

### 4.4 Limitación en la Longitud de Cadenas para Simulación

**Limitación**: El simulador tiene un límite máximo de 10,000 pasos de ejecución para evitar bucles infinitos o procesos excesivamente largos.

**Impacto**: Cadenas muy largas o autómatas con muchas transiciones posibles pueden no completar la simulación si se alcanza este límite.

### 4.5 Dependencia Externa: Graphviz

**Limitación**: La aplicación requiere que Graphviz esté instalado en el sistema para generar los diagramas.

**Impacto**: Los usuarios deben instalar Graphviz previamente, lo que puede ser una barrera para algunos usuarios. Sin Graphviz, la aplicación puede ejecutarse pero no generará los diagramas visuales.

## 5. Arquitectura del Sistema

### 5.1 Patrón de Diseño: Modelo-Vista-Controlador (MVC)

El proyecto está estructurado siguiendo el patrón MVC, separando las responsabilidades en tres capas principales:

#### 5.1.1 Modelo (`Modelo/`)

Contiene la lógica de negocio y las estructuras de datos:

- **`PDA.java`**: Representa el autómata de pila con sus estados, transiciones, pilas y restricciones.
- **`GeneradorPDA.java`**: Implementa el algoritmo de generación automática del autómata.
- **`SimuladorPDA.java`**: Ejecuta la simulación del autómata sobre cadenas de entrada.
- **`LenguajeDescriptor.java`**: Encapsula la descripción del lenguaje (símbolos, variables, restricciones).
- **`Restriccion.java`**: Representa una restricción sobre una variable del lenguaje.
- **`ConfiguracionPDA.java`**: Representa una configuración instantánea del PDA durante la simulación.
- **`TransicionClave.java` y `TransicionAccion.java`**: Representan las transiciones del autómata.
- **`AutomataDemo.java`**: Contiene ejemplos predefinidos de autómatas.

#### 5.1.2 Vista (`Vista/`)

Contiene los componentes de la interfaz gráfica:

- **`MainView.java`**: Ventana principal con pestañas para definición, diagrama, transiciones y simulación.
- **`AutomataPanel.java`**: Panel que muestra el diagrama del autómata generado con Graphviz.
- **`TemaDark.java`**: (No utilizado actualmente) Clase para temas de interfaz.

#### 5.1.3 Controlador (`Control/`)

Gestiona la interacción entre la vista y el modelo:

- **`MainController.java`**: Coordina las acciones del usuario, valida entradas y actualiza la vista según los cambios en el modelo.

### 5.2 Flujo de Ejecución

1. **Definición del Lenguaje**: El usuario define símbolos y restricciones en la pestaña "Definición".
2. **Generación**: Al hacer clic en "Generar Autómata", el controlador crea un `LenguajeDescriptor` y lo pasa al `GeneradorPDA`.
3. **Construcción del PDA**: El generador construye el autómata creando estados, transiciones y pilas.
4. **Visualización**: El PDA generado se muestra en la pestaña "Diagrama" usando Graphviz.
5. **Simulación**: El usuario puede ingresar cadenas en la pestaña "Simulación" para verificar su pertenencia al lenguaje.

## 6. Tecnologías Utilizadas

### 6.1 Lenguaje de Programación

- **Java 11**: Lenguaje principal del proyecto. Se utiliza Java 11 por su estabilidad y amplio soporte.

### 6.2 Bibliotecas y Frameworks

- **Java Swing**: Para la construcción de la interfaz gráfica de usuario.
- **Graphviz Java API (guru.nidi:graphviz-java v0.18.1)**: Para la generación de diagramas de autómatas.
- **SLF4J (Simple Logging Facade for Java)**: Requerida por Graphviz para el registro de eventos.

### 6.3 Herramientas de Desarrollo

- **Maven**: Gestión de dependencias y construcción del proyecto.
- **NetBeans IDE**: IDE recomendado para el desarrollo, aunque el proyecto puede abrirse en cualquier IDE compatible con Maven.

### 6.4 Dependencias Externas

- **Graphviz**: Herramienta de visualización de grafos que debe estar instalada en el sistema.

## 7. Estructura del Proyecto

```
Automatas-pila/
├── src/
│   └── main/
│       └── java/
│           ├── com/automatas/
│           │   └── MainApp.java          # Punto de entrada de la aplicación
│           ├── Control/
│           │   └── MainController.java   # Controlador principal
│           ├── Modelo/
│           │   ├── PDA.java
│           │   ├── GeneradorPDA.java
│           │   ├── SimuladorPDA.java
│           │   ├── LenguajeDescriptor.java
│           │   ├── Restriccion.java
│           │   ├── ConfiguracionPDA.java
│           │   ├── TransicionClave.java
│           │   ├── TransicionAccion.java
│           │   ├── TransicionCompleta.java
│           │   ├── AutomataDemo.java
│           │   └── ParserLenguaje.java
│           └── Vista/
│               ├── MainView.java          # Ventana principal
│               ├── AutomataPanel.java     # Panel del diagrama
│               └── TemaDark.java
├── pom.xml                                # Configuración Maven
├── README.md                               # Documentación básica
└── nbproject/                              # Configuración NetBeans
```

## 8. Funcionalidades Detalladas

### 8.1 Definición de Lenguajes

El usuario puede definir un lenguaje mediante:

1. **Selección de Símbolos**: Agregar hasta 3 símbolos (a, b, c) desde la interfaz.
2. **Asignación de Variables**: Cada símbolo se asocia automáticamente con una variable (n para 'a', m para 'b', p para 'c').
3. **Definición de Restricciones**: Para cada variable, se puede definir una restricción con:
   - Variable: n, m o p
   - Operador: =, >, o >=
   - Expresión: número, variable, o expresión simple (2n, n+2, n-3)

### 8.2 Generación del Autómata

El algoritmo de generación:

1. Crea un estado inicial.
2. Para cada símbolo del lenguaje:
   - Crea una pila asociada al símbolo.
   - Crea estados de lectura.
   - Genera transiciones que apilan símbolos cuando se leen.
3. Crea un estado de verificación final.
4. Genera transiciones de verificación que desapilan símbolos según las restricciones.
5. Marca estados de aceptación según las condiciones del lenguaje.

### 8.3 Visualización

El diagrama generado muestra:
- **Estados normales**: Círculos simples en color azul claro.
- **Estados de aceptación**: Círculos dobles en color verde claro.
- **Estado inicial**: Marcado con una flecha roja desde un nodo invisible "inicio".
- **Transiciones**: Flechas etiquetadas con la información de la transición (pila, símbolo, tope, operación).

### 8.4 Simulación

El simulador implementa un algoritmo de búsqueda en anchura (BFS) que:

1. Comienza desde el estado inicial con la cadena completa.
2. Explora todas las transiciones posibles desde cada configuración.
3. Mantiene un registro de configuraciones visitadas para evitar ciclos infinitos.
4. Valida las restricciones cuando se alcanza un estado de aceptación con la cadena vacía.
5. Retorna verdadero si la cadena es aceptada, falso en caso contrario.

### 8.5 Validación de Restricciones

El sistema valida las restricciones:

1. **Conteo de Símbolos**: Cuenta las ocurrencias de cada símbolo en la cadena de entrada.
2. **Mapeo a Variables**: Asocia cada símbolo con su variable correspondiente.
3. **Evaluación de Expresiones**: Evalúa las expresiones en las restricciones (ej: si m=2n, calcula 2*n y compara con m).
4. **Verificación de Operadores**: Verifica que se cumplan todas las restricciones según sus operadores.

## 9. Guía de Uso

Esta sección explica paso a paso cómo usar la aplicación para generar y trabajar con autómatas de pila.

### 9.1 Iniciar la Aplicación

1. Ejecuta la aplicación (desde NetBeans, JAR o .exe)
2. Se abrirá la ventana principal con varias pestañas:
   - **Definición**: Para definir el lenguaje
   - **Diagrama**: Para visualizar el autómata
   - **Transiciones**: Para ver la tabla de transiciones
   - **Simulación**: Para probar cadenas

### 9.2 Definir un Lenguaje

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

### 9.3 Visualizar el Diagrama

1. Haz clic en la pestaña **"Diagrama"**
2. Verás una representación gráfica del autómata generado:
   - **Estados**: Representados como círculos o elipses
   - **Estado inicial**: Marcado con una flecha entrante
   - **Estados de aceptación**: Marcados con doble círculo
   - **Transiciones**: Flechas etiquetadas con la información de la transición
3. Puedes hacer scroll y zoom para ver mejor el diagrama
4. El diagrama se actualiza automáticamente cada vez que generas un nuevo autómata

**Nota:** Si el diagrama no aparece, verifica que Graphviz esté instalado correctamente.

### 9.4 Ver las Transiciones

1. Haz clic en la pestaña **"Transiciones"**
2. Verás una tabla con todas las transiciones del autómata
3. Cada fila muestra:
   - **Pila**: Nombre de la pila utilizada
   - **Símbolo**: Símbolo de entrada (o ε para transición vacía)
   - **Tope**: Símbolo en el tope de la pila
   - **Estado**: Estado destino de la transición
   - **Operación**: Operación realizada en la pila (push/pop)

Esta tabla es útil para entender cómo funciona el autómata paso a paso.

### 9.5 Simular Cadenas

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
  - `aaabbbbbb` → **NO VÁLIDA** (n=2, m=5, pero m≠2n ✗)

### 9.6 Ejemplos Prácticos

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

### 9.7 Consejos y Mejores Prácticas

1. **Empieza con ejemplos**: Usa los ejemplos predefinidos para familiarizarte con la interfaz
2. **Verifica las restricciones**: Asegúrate de que las restricciones sean lógicamente consistentes
3. **Prueba múltiples cadenas**: Simula varias cadenas para entender mejor el lenguaje
4. **Revisa el diagrama**: El diagrama visual ayuda a entender la estructura del autómata
5. **Consulta la tabla de transiciones**: Útil para entender el funcionamiento detallado

### 9.8 Limitaciones a Tener en Cuenta

- **Máximo 3 símbolos**: Solo puedes usar a, b, c
- **No fracciones**: No puedes usar expresiones como `n/2` o `m/3`
- **Operadores limitados**: Solo `=`, `>`, `>=`
- **Variables simples**: Solo letras minúsculas (n, m, p)

## 10. Ejemplos de Uso

### 9.1 Ejemplo 1: Lenguaje a^n b^m donde n>0 y m=2n

**Definición**:
- Símbolos: a, b
- Restricciones:
  - n > 0
  - m = 2n

**Cadenas aceptadas**: 
- `abb` (n=1, m=2, m=2*1 ✓)
- `aabbbb` (n=2, m=4, m=2*2 ✓)

**Cadenas rechazadas**:
- `bb` (n=0, viola n>0)
- `aabb` (n=2, m=2, m≠2*2)

### 9.2 Ejemplo 2: Lenguaje a^n b^m c^p donde n>=0, m>n, p=n

**Definición**:
- Símbolos: a, b, c
- Restricciones:
  - n >= 0
  - m > n
  - p = n

**Cadenas aceptadas**:
- `bcc` (n=0, m=1, p=0, m>0 ✓, p=0 ✓)
- `abbcc` (n=1, m=2, p=1, m>1 ✓, p=1 ✓)

**Cadenas rechazadas**:
- `aa` (falta b y c)
- `aabbcc` (n=2, m=2, p=2, m no es > n)

## 11. Conclusiones

Este proyecto demuestra la implementación exitosa de un generador automático de autómatas de pila con las siguientes contribuciones:

1. **Automatización**: Simplifica significativamente el proceso de construcción de autómatas de pila a partir de descripciones de lenguajes formales.

2. **Visualización**: La integración con Graphviz proporciona una representación visual clara y profesional de los autómatas generados.

3. **Validación**: El simulador permite verificar la corrección de los autómatas generados mediante pruebas con cadenas de ejemplo.

4. **Limitaciones Identificadas**: El proyecto reconoce sus limitaciones (3 símbolos máximo, expresiones no fraccionarias) que pueden ser abordadas en futuras versiones.

5. **Arquitectura Sólida**: El uso del patrón MVC facilita el mantenimiento y la extensibilidad del código.



