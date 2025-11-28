# Explicación Detallada: Creación del Autómata y Simulación

## 📋 Tabla de Contenidos
1. [Creación del Autómata - Ejemplo Paso a Paso](#creación-del-autómata)
2. [Simulación del Autómata - Ejemplo Paso a Paso](#simulación-del-autómata)
3. [Ejemplos Completos con Código](#ejemplos-completos)

---

## 🔧 Creación del Autómata

### Ejemplo: Lenguaje `a^n b^m donde n>0, m=2n`

### Paso 1: Entrada del Usuario

El usuario define:
- **Símbolos**: `['a', 'b']`
- **Variables**: `['n', 'm']`
- **Restricciones**: 
  - `n > 0`
  - `m = 2n`

### Paso 2: Construcción del LenguajeDescriptor

```java
// En MainController.java, línea 163
LenguajeDescriptor ld = new LenguajeDescriptor(
    Arrays.asList('a', 'b'),      // símbolos
    Arrays.asList("n", "m"),      // variables
    Arrays.asList(
        new Restriccion("n", ">", "0"),
        new Restriccion("m", "=", "2n")
    )
);
```

### Paso 3: Generación del PDA - Código Detallado

#### 3.1 Inicialización (líneas 8-21)

```java
// GeneradorPDA.java
public PDA generar(LenguajeDescriptor ld) {
    contadorEstados = 0;  // Reinicia contador: q0, q1, q2...
    PDA pda = new PDA();
    
    List<Character> simbolos = ld.getSimbolos();      // ['a', 'b']
    List<String> variables = ld.getVariables();        // ['n', 'm']
    
    // Guardar restricciones en el PDA
    pda.setRestricciones(ld.getRestricciones());
    
    // Crear mapeo: 'a' → 'n', 'b' → 'm'
    Map<Character, String> simboloAVariable = new HashMap<>();
    simboloAVariable.put('a', "n");
    simboloAVariable.put('b', "m");
    pda.setSimboloAVariable(simboloAVariable);
```

**Resultado hasta aquí:**
- PDA creado
- Restricciones guardadas: `[n>0, m=2n]`
- Mapeo guardado: `{'a'→'n', 'b'→'m'}`

#### 3.2 Crear Estado Inicial (líneas 23-24)

```java
    String estadoInicial = nuevoEstado();  // Retorna "q0"
    pda.addEstado("q0", true, false);      // true=inicial, false=no aceptación
```

**Estados hasta ahora:** `{q0}` (inicial)

#### 3.3 Fase de Lectura - Bucle Principal (líneas 28-50)

Este bucle crea las transiciones para **apilar** cada símbolo.

##### Iteración 1: Símbolo 'a' (i=0)

```java
    for (int i = 0; i < simbolos.size(); i++) {  // i=0, símbolo='a'
        char simbolo = simbolos.get(i);           // 'a'
        String variable = variables.get(i);       // "n"
        String nombrePila = String.valueOf(simbolo).toUpperCase();  // "A"
        
        pda.addPila("A");  // Crea pila A para el símbolo 'a'
        
        String estadoLectura = nuevoEstado();  // "q1"
        pda.addEstado("q1", false, false);
```

**Transiciones creadas para 'a':**

```java
        // Transición 1: Leer 'a' cuando el tope es X0 (marcador inicial)
        // Apila: A + X0 = "AX0" (apila A encima de X0)
        pda.addTransicion(
            "q0",      // estado origen
            "A",       // pila a usar
            'a',       // símbolo de entrada
            "X0",      // tope de pila debe ser X0
            "q0",      // estado destino (se queda en q0 para seguir leyendo 'a')
            "AX0"      // operación: apila A, luego X0
        );
        
        // Transición 2: Leer 'a' cuando ya hay 'a' apilados (tope es A)
        // Apila: A + A = "AA" (apila dos A)
        pda.addTransicion(
            "q0", "A", 'a', "A", "q0", "AA"
        );
        
        // Transición 3: Transición ε cuando tope es X0 (pasar a leer siguiente símbolo)
        pda.addTransicion(
            "q0", "A", null, "X0", "q1", "X0"  // null = ε (transición vacía)
        );
        
        // Transición 4: Transición ε cuando tope es A (pasar a leer siguiente símbolo)
        pda.addTransicion(
            "q0", "A", null, "A", "q1", "A"
        );
        
        estadoActual = "q1";  // Ahora estamos en q1, listos para leer 'b'
    }
```

**Estados hasta ahora:** `{q0, q1}`

**Transiciones creadas:**
```
q0 --[A, a, X0]--> q0 (apila AX0)
q0 --[A, a, A]--> q0 (apila AA)
q0 --[A, ε, X0]--> q1 (pasa a leer b)
q0 --[A, ε, A]--> q1 (pasa a leer b)
```

##### Iteración 2: Símbolo 'b' (i=1)

```java
    // i=1, símbolo='b'
    char simbolo = 'b';
    String nombrePila = "B";
    
    pda.addPila("B");  // Crea pila B
    
    String estadoLectura = nuevoEstado();  // "q2"
    pda.addEstado("q2", false, false);
```

**Transiciones creadas para 'b':**

```java
        // Transición 1: Leer 'b' cuando el tope es X0
        pda.addTransicion("q1", "B", 'b', "X0", "q1", "BX0");
        
        // Transición 2: Leer 'b' cuando ya hay 'b' apilados
        pda.addTransicion("q1", "B", 'b', "B", "q1", "BB");
        
        // Transición 3: Transición ε para pasar a verificación
        pda.addTransicion("q1", "B", null, "X0", "q2", "X0");
        pda.addTransicion("q1", "B", null, "B", "q2", "B");
        
        estadoActual = "q2";  // Ahora estamos en q2 (estado de verificación)
    }
```

**Estados hasta ahora:** `{q0, q1, q2}`

#### 3.4 Fase de Verificación - Desapilar (líneas 52-58)

```java
    String estadoVerificacion = nuevoEstado();  // "q3"
    pda.addEstado("q3", false, false);
    
    // Desapilar todas las pilas (en orden inverso: b, a)
    for (int i = simbolos.size() - 1; i >= 0; i--) {
        String nombrePila = String.valueOf(simbolos.get(i)).toUpperCase();
        
        // Desapila la pila B (último símbolo)
        pda.addTransicion("q2", "B", null, "B", "q3", "ε");  // ε = solo desapila
        
        // Desapila la pila A (primer símbolo)
        pda.addTransicion("q2", "A", null, "A", "q3", "ε");
    }
```

**Estados hasta ahora:** `{q0, q1, q2, q3}`

#### 3.5 Estado Final de Aceptación (líneas 60-65)

```java
    String estadoFinal = nuevoEstado();  // "q4"
    pda.addEstado("q4", false, true);    // true = estado de aceptación
    
    // Verificar que todas las pilas estén vacías (solo tienen X0)
    for (String nombrePila : pda.getNombresPilas()) {
        pda.addTransicion("q3", "A", null, "X0", "q4", "X0");
        pda.addTransicion("q3", "B", null, "X0", "q4", "X0");
    }
    
    return pda;
}
```

**Estados finales:** `{q0, q1, q2, q3, q4}`
- **Inicial:** q0
- **Aceptación:** q4

### Resumen de la Estructura Generada

```
Estados: {q0, q1, q2, q3, q4}
Estado inicial: q0
Estados de aceptación: {q4}
Pilas: {A, B}

Transiciones principales:
- q0 → q0: Lee 'a', apila en pila A
- q0 → q1: Transición ε, pasa a leer 'b'
- q1 → q1: Lee 'b', apila en pila B
- q1 → q2: Transición ε, pasa a verificación
- q2 → q3: Desapila pilas A y B
- q3 → q4: Verifica que pilas estén vacías (solo X0)
```

---

## 🎮 Simulación del Autómata

### Ejemplo: Simular la cadena "abb" con el PDA generado

### Paso 1: Inicialización (líneas 8-18)

```java
// SimuladorPDA.java
public boolean acepta(PDA pda, String entrada, List<String> trazas) {
    // entrada = "abb"
    
    // Crear pilas iniciales con marcador X0
    Map<String, Deque<String>> pilasIniciales = new HashMap<>();
    
    // Pila A: [X0] (X0 en el tope)
    Deque<String> pilaA = new ArrayDeque<>();
    pilaA.push("X0");
    pilasIniciales.put("A", pilaA);
    
    // Pila B: [X0]
    Deque<String> pilaB = new ArrayDeque<>();
    pilaB.push("X0");
    pilasIniciales.put("B", pilaB);
    
    // Configuración inicial
    ConfiguracionPDA confInicial = new ConfiguracionPDA(
        "q0",           // estado inicial
        "abb",          // cadena completa por leer
        pilasIniciales  // pilas: A=[X0], B=[X0]
    );
```

**Configuración inicial:**
```
Estado: q0
Entrada restante: "abb"
Pilas: A=[X0], B=[X0]
```

### Paso 2: Búsqueda en Anchura (BFS) - Bucle Principal (líneas 20-64)

```java
    Queue<ConfiguracionPDA> cola = new LinkedList<>();
    cola.add(confInicial);  // Agregar configuración inicial
    
    Set<String> visitados = new HashSet<>();  // Evitar ciclos
    int pasos = 0;
    
    while (!cola.isEmpty() && pasos < maxPasos) {
        ConfiguracionPDA actual = cola.poll();  // Toma primera configuración
        pasos++;
        
        // Evitar procesar configuraciones ya visitadas
        String clave = generarClave(actual);
        if (visitados.contains(clave)) continue;
        visitados.add(clave);
        
        trazas.add(actual.toString());  // Guardar traza para mostrar
```

### Paso 3: Verificar Aceptación (líneas 35-41)

```java
        // Si la cadena está vacía Y estamos en estado de aceptación
        if (actual.getEntradaRestante().isEmpty() && 
            pda.getEstadosAceptacion().contains(actual.getEstado())) {
            
            // Validar restricciones antes de aceptar
            if (validarRestricciones(pda, confInicial.getEntradaRestante())) {
                return true;  // ¡Cadena aceptada!
            }
        }
```

### Paso 4: Explorar Transiciones (líneas 43-63)

```java
        // Obtener siguiente símbolo a leer (o null si ya terminó)
        Character simboloActual = actual.getEntradaRestante().isEmpty() ? 
                                  null : actual.getEntradaRestante().charAt(0);
        
        // Explorar todas las pilas
        for (String nombrePila : pda.getNombresPilas()) {  // Para cada pila: A, B
            Deque<String> pila = actual.getPilas().get(nombrePila);
            if (pila == null || pila.isEmpty()) continue;
            
            String tope = pila.peek();  // Ver tope sin desapilar
            
            // Probar con símbolo actual Y con transición ε (null)
            for (Character s : Arrays.asList(simboloActual, null)) {
                if (s != null && actual.getEntradaRestante().isEmpty()) continue;
                
                // Buscar transición que coincida
                TransicionClave clave2 = new TransicionClave(nombrePila, s, tope);
                TransicionAccion accion = pda.getDelta().get(clave2);
                
                if (accion != null) {
                    // Aplicar transición y crear nueva configuración
                    ConfiguracionPDA nueva = aplicarTransicion(actual, nombrePila, s, accion);
                    if (nueva != null) cola.add(nueva);  // Agregar a la cola
                }
            }
        }
    }
    
    return false;  // No se encontró camino de aceptación
}
```

### Ejemplo de Ejecución Paso a Paso

#### Iteración 1: Configuración Inicial

```
Configuración actual: (q0, "abb", Pilas: {A=[X0], B=[X0]})
```

**Transiciones posibles:**
- `TransicionClave("A", 'a', "X0")` → Encuentra transición: `q0 → q0, apila AX0`
- `TransicionClave("A", null, "X0")` → Encuentra transición: `q0 → q1, mantiene X0`
- `TransicionClave("B", 'a', "X0")` → No hay transición (no se puede leer 'a' en pila B)
- `TransicionClave("B", null, "X0")` → No hay transición

**Aplicar transición 1:** Leer 'a' en pila A
```java
aplicarTransicion(actual, "A", 'a', accion) {
    // Desapilar tope
    pilaA.pop();  // Quita X0
    
    // Apilar según operación "AX0"
    // Split: ["A", "X0"]
    pilaA.push("X0");  // Primero X0
    pilaA.push("A");   // Luego A
    
    // Avanzar en la cadena
    nuevaEntrada = "abb".substring(1) = "bb"
    
    return new ConfiguracionPDA("q0", "bb", {A=[A, X0], B=[X0]})
}
```

**Nueva configuración agregada a la cola:**
```
(q0, "bb", Pilas: {A=[A, X0], B=[X0]})
```

#### Iteración 2: Seguir leyendo 'a' o pasar a 'b'

**Configuración:** `(q0, "bb", Pilas: {A=[A, X0], B=[X0]})`

**Transiciones posibles:**
- `TransicionClave("A", 'b', "A")` → No hay (no se puede leer 'b' en pila A)
- `TransicionClave("A", null, "A")` → Encuentra: `q0 → q1, mantiene A`
- `TransicionClave("B", 'b', "X0")` → Encuentra: `q1 → q1, apila BX0`

**Aplicar transición:** Pasar a leer 'b' (transición ε)
```java
aplicarTransicion(actual, "A", null, accion) {
    // Desapilar tope A
    pilaA.pop();  // Quita A
    
    // Operación "A" = apilar A
    pilaA.push("A");
    
    // No avanzar en cadena (es transición ε)
    nuevaEntrada = "bb"  // Sin cambios
    
    return new ConfiguracionPDA("q1", "bb", {A=[A, X0], B=[X0]})
}
```

**Nueva configuración:**
```
(q1, "bb", Pilas: {A=[A, X0], B=[X0]})
```

#### Iteración 3: Leer primera 'b'

**Configuración:** `(q1, "bb", Pilas: {A=[A, X0], B=[X0]})`

**Aplicar transición:** Leer 'b' en pila B
```java
aplicarTransicion(actual, "B", 'b', accion) {
    pilaB.pop();  // Quita X0
    pilaB.push("X0");
    pilaB.push("B");  // Apila B
    
    nuevaEntrada = "bb".substring(1) = "b"
    
    return new ConfiguracionPDA("q1", "b", {A=[A, X0], B=[B, X0]})
}
```

**Nueva configuración:**
```
(q1, "b", Pilas: {A=[A, X0], B=[B, X0]})
```

#### Iteración 4: Leer segunda 'b'

**Configuración:** `(q1, "b", Pilas: {A=[A, X0], B=[B, X0]})`

**Aplicar transición:** Leer 'b' en pila B (tope es B)
```java
aplicarTransicion(actual, "B", 'b', accion) {
    pilaB.pop();  // Quita B
    pilaB.push("B");
    pilaB.push("B");  // Apila BB
    
    nuevaEntrada = "b".substring(1) = ""
    
    return new ConfiguracionPDA("q1", "", {A=[A, X0], B=[B, B, X0]})
}
```

**Nueva configuración:**
```
(q1, "", Pilas: {A=[A, X0], B=[B, B, X0]})
```

#### Iteración 5: Pasar a Verificación

**Configuración:** `(q1, "", Pilas: {A=[A, X0], B=[B, B, X0]})`

**Aplicar transición:** Transición ε para pasar a verificación
```java
aplicarTransicion(actual, "B", null, accion) {
    pilaB.pop();  // Quita B
    // Operación "B" = apilar B
    pilaB.push("B");
    
    nuevaEntrada = ""  // Ya está vacía
    
    return new ConfiguracionPDA("q2", "", {A=[A, X0], B=[B, X0]})
}
```

#### Iteración 6-7: Desapilar Pilas

**Configuración:** `(q2, "", Pilas: {A=[A, X0], B=[B, X0]})`

**Desapilar pila B:**
```java
aplicarTransicion(actual, "B", null, accion) {
    pilaB.pop();  // Quita B
    // Operación "ε" = no apilar nada
    
    return new ConfiguracionPDA("q3", "", {A=[A, X0], B=[X0]})
}
```

**Desapilar pila A:**
```java
aplicarTransicion(actual, "A", null, accion) {
    pilaA.pop();  // Quita A
    // Operación "ε" = no apilar nada
    
    return new ConfiguracionPDA("q3", "", {A=[X0], B=[X0]})
}
```

#### Iteración 8: Verificar Pilas Vacías

**Configuración:** `(q3, "", Pilas: {A=[X0], B=[X0]})`

**Aplicar transición:** Verificar que pila A solo tiene X0
```java
aplicarTransicion(actual, "A", null, accion) {
    pilaA.pop();  // Quita X0
    pilaA.push("X0");  // Apila X0
    
    return new ConfiguracionPDA("q4", "", {A=[X0], B=[X0]})
}
```

**Configuración final:**
```
(q4, "", Pilas: {A=[X0], B=[X0]})
```

#### Paso 5: Validar Restricciones (líneas 103-160)

```java
    // Estado: q4 (aceptación)
    // Entrada restante: "" (vacía)
    // → Se llama a validarRestricciones
    
    private boolean validarRestricciones(PDA pda, String cadena) {
        // cadena = "abb" (cadena original)
        
        // 1. Contar ocurrencias de cada símbolo
        Map<Character, Integer> conteoSimbolos = new HashMap<>();
        conteoSimbolos.put('a', 1);  // Una 'a'
        conteoSimbolos.put('b', 2);  // Dos 'b'
        
        // 2. Mapear símbolos a variables
        Map<String, Integer> valoresVariables = new HashMap<>();
        valoresVariables.put("n", 1);  // 'a' → n = 1
        valoresVariables.put("m", 2);  // 'b' → m = 2
        
        // 3. Validar cada restricción
        // Restricción 1: n > 0
        String variable = "n";
        String operador = ">";
        String expresion = "0";
        
        Integer valorVariable = 1;  // n = 1
        int valorEsperado = evaluarExpresion("0", valoresVariables);  // = 0
        
        boolean cumple = (1 > 0);  // true ✓
        
        // Restricción 2: m = 2n
        variable = "m";
        operador = "=";
        expresion = "2n";
        
        valorVariable = 2;  // m = 2
        valorEsperado = evaluarExpresion("2n", valoresVariables);
        // evaluarExpresion("2n"):
        //   - Coincide con patrón "\\d+[a-z]" (número seguido de variable)
        //   - coeficiente = 2
        //   - variable = "n"
        //   - valor = valoresVariables.get("n") = 1
        //   - return 2 * 1 = 2
        
        cumple = (2 == 2);  // true ✓
        
        // Ambas restricciones se cumplen
        return true;  // ¡Cadena aceptada!
    }
```

**Resultado:** `true` → La cadena "abb" es **ACEPTADA**

---

## 📊 Ejemplos Completos con Código

### Ejemplo 1: Lenguaje `a^n b^m donde n>0, m=2n`

#### Generación:

```java
// Input del usuario
LenguajeDescriptor ld = new LenguajeDescriptor(
    Arrays.asList('a', 'b'),
    Arrays.asList("n", "m"),
    Arrays.asList(
        new Restriccion("n", ">", "0"),
        new Restriccion("m", "=", "2n")
    )
);

// Generar PDA
GeneradorPDA generador = new GeneradorPDA();
PDA pda = generador.generar(ld);

// Resultado:
// Estados: {q0, q1, q2, q3, q4}
// Estado inicial: q0
// Estado aceptación: q4
// Pilas: {A, B}
// Transiciones: 12 transiciones
```

#### Simulación de "abb":

```java
SimuladorPDA simulador = new SimuladorPDA();
List<String> trazas = new ArrayList<>();
boolean resultado = simulador.acepta(pda, "abb", trazas);

// Proceso:
// 1. (q0, "abb", {A=[X0], B=[X0]})
// 2. (q0, "bb", {A=[A, X0], B=[X0]})  ← leyó 'a'
// 3. (q1, "bb", {A=[A, X0], B=[X0]})  ← transición ε
// 4. (q1, "b", {A=[A, X0], B=[B, X0]})  ← leyó 'b'
// 5. (q1, "", {A=[A, X0], B=[B, B, X0]})  ← leyó 'b'
// 6. (q2, "", {A=[A, X0], B=[B, X0]})  ← transición ε
// 7. (q3, "", {A=[A, X0], B=[X0]})  ← desapiló B
// 8. (q3, "", {A=[X0], B=[X0]})  ← desapiló A
// 9. (q4, "", {A=[X0], B=[X0]})  ← estado aceptación
// 10. Validar restricciones: n=1, m=2 → n>0 ✓, m=2n ✓
// Resultado: true (ACEPTADA)
```

#### Simulación de "ab":

```java
boolean resultado = simulador.acepta(pda, "ab", trazas);

// Proceso similar...
// Al llegar a q4:
// Validar restricciones: n=1, m=1
//   - n > 0: ✓ (1 > 0)
//   - m = 2n: ✗ (1 ≠ 2*1 = 2)
// Resultado: false (RECHAZADA)
```

### Ejemplo 2: Lenguaje `a^n b^m c^p donde n>=0, m>n, p=n`

#### Generación:

```java
LenguajeDescriptor ld = new LenguajeDescriptor(
    Arrays.asList('a', 'b', 'c'),
    Arrays.asList("n", "m", "p"),
    Arrays.asList(
        new Restriccion("n", ">=", "0"),
        new Restriccion("m", ">", "n"),
        new Restriccion("p", "=", "n")
    )
);

PDA pda = generador.generar(ld);

// Resultado:
// Estados: {q0, q1, q2, q3, q4, q5}
// Pilas: {A, B, C}
// Transiciones: ~18 transiciones
```

#### Simulación de "abbc":

```java
boolean resultado = simulador.acepta(pda, "abbc", trazas);

// Conteo: n=1 (una 'a'), m=2 (dos 'b'), p=1 (una 'c')
// Validar restricciones:
//   - n >= 0: ✓ (1 >= 0)
//   - m > n: ✓ (2 > 1)
//   - p = n: ✓ (1 = 1)
// Resultado: true (ACEPTADA)
```

---

## 🔍 Detalles Técnicos Importantes

### 1. Operaciones de Pila

Las operaciones de pila se codifican como strings:

```java
// Ejemplo: "AX0"
// Split por mayúsculas: ["A", "X0"]
// Se apilan en orden inverso:
pila.push("X0");  // Primero
pila.push("A");   // Luego
// Resultado: [A, X0] (A en el tope)

// Ejemplo: "AA"
// Split: ["A", "A"]
pila.push("A");
pila.push("A");
// Resultado: [A, A] (A en el tope)

// Ejemplo: "ε"
// No se apila nada, solo se desapila
```

### 2. Búsqueda en Anchura (BFS)

El simulador usa BFS para explorar **todas** las posibles rutas:

```java
// Ventajas:
// - Encuentra la solución más corta
// - Explora todas las posibilidades
// - Evita ciclos infinitos con conjunto de visitados

// Desventaja:
// - Puede ser lento para autómatas grandes
// - Límite de 10,000 pasos para evitar bucles infinitos
```

### 3. Evaluación de Expresiones

El método `evaluarExpresion` soporta:

```java
// Números: "0", "5", "10"
evaluarExpresion("5", valores) → 5

// Variables: "n", "m", "p"
evaluarExpresion("n", valores) → valores.get("n")

// Multiplicación: "2n", "3m"
evaluarExpresion("2n", valores) → 2 * valores.get("n")

// Suma: "n+2", "m+5"
evaluarExpresion("n+2", valores) → valores.get("n") + 2

// Resta: "n-2", "m-3"
evaluarExpresion("n-2", valores) → valores.get("n") - 2
```

---

## 📝 Resumen

### Creación del Autómata:
1. **Inicialización**: Crea PDA, guarda restricciones y mapeos
2. **Estado inicial**: Crea q0
3. **Fase de lectura**: Para cada símbolo, crea pila y transiciones de apilado
4. **Fase de verificación**: Crea transiciones de desapilado
5. **Estado final**: Crea estado de aceptación

### Simulación:
1. **Inicialización**: Crea configuración inicial con pilas con X0
2. **BFS**: Explora todas las transiciones posibles
3. **Aceptación**: Verifica si cadena vacía y estado de aceptación
4. **Validación**: Cuenta símbolos, mapea a variables, evalúa restricciones
5. **Resultado**: Retorna true/false

Este diseño permite generar y simular autómatas de pila de forma automática a partir de descripciones simples de lenguajes formales.

