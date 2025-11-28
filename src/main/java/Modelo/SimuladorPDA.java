package Modelo;

import java.util.*;

public class SimuladorPDA {
    private int maxPasos = 10000;

    public boolean acepta(PDA pda, String entrada, List<String> trazas) {
        Map<String, Deque<String>> pilasIniciales = new HashMap<>();
        for (String nombrePila : pda.getNombresPilas()) {
            Deque<String> pila = new ArrayDeque<>();
            pila.push("X0");
            pilasIniciales.put(nombrePila, pila);
        }

        ConfiguracionPDA confInicial = new ConfiguracionPDA(
            pda.getEstadoInicial(), entrada, pilasIniciales
        );

        Queue<ConfiguracionPDA> cola = new LinkedList<>();
        cola.add(confInicial);
        Set<String> visitados = new HashSet<>();
        int pasos = 0;

        while (!cola.isEmpty() && pasos < maxPasos) {
            ConfiguracionPDA actual = cola.poll();
            pasos++;

            String clave = generarClave(actual);
            if (visitados.contains(clave)) continue;
            visitados.add(clave);

            trazas.add(actual.toString());

            if (actual.getEntradaRestante().isEmpty() && 
                pda.getEstadosAceptacion().contains(actual.getEstado())) {
                // Validar restricciones antes de aceptar
                if (validarRestricciones(pda, confInicial.getEntradaRestante())) {
                    return true;
                }
            }

            Character simboloActual = actual.getEntradaRestante().isEmpty() ? 
                                      null : actual.getEntradaRestante().charAt(0);

            for (String nombrePila : pda.getNombresPilas()) {
                Deque<String> pila = actual.getPilas().get(nombrePila);
                if (pila == null || pila.isEmpty()) continue;

                String tope = pila.peek();

                for (Character s : Arrays.asList(simboloActual, null)) {
                    if (s != null && actual.getEntradaRestante().isEmpty()) continue;

                    TransicionClave clave2 = new TransicionClave(nombrePila, s, tope);
                    TransicionAccion accion = pda.getDelta().get(clave2);

                    if (accion != null) {
                        ConfiguracionPDA nueva = aplicarTransicion(actual, nombrePila, s, accion);
                        if (nueva != null) cola.add(nueva);
                    }
                }
            }
        }

        return false;
    }

    private ConfiguracionPDA aplicarTransicion(ConfiguracionPDA conf, String nombrePila,
                                               Character simbolo, TransicionAccion accion) {
        Map<String, Deque<String>> nuevasPilas = new HashMap<>();
        for (Map.Entry<String, Deque<String>> entry : conf.getPilas().entrySet()) {
            nuevasPilas.put(entry.getKey(), new ArrayDeque<>(entry.getValue()));
        }

        Deque<String> pila = nuevasPilas.get(nombrePila);
        if (pila == null || pila.isEmpty()) return null;

        pila.pop();

        String operacion = accion.getOperacionPila();
        if (!operacion.equals("ε")) {
            String[] elementos = operacion.split("(?=[A-Z])");
            for (int i = elementos.length - 1; i >= 0; i--) {
                if (!elementos[i].isEmpty()) {
                    pila.push(elementos[i]);
                }
            }
        }

        String nuevaEntrada = conf.getEntradaRestante();
        if (simbolo != null && !nuevaEntrada.isEmpty()) {
            nuevaEntrada = nuevaEntrada.substring(1);
        }

        return new ConfiguracionPDA(accion.getNuevoEstado(), nuevaEntrada, nuevasPilas);
    }

    private String generarClave(ConfiguracionPDA conf) {
        return conf.getEstado() + "|" + conf.getEntradaRestante() + "|" + conf.getPilas().toString();
    }
    
    private boolean validarRestricciones(PDA pda, String cadena) {
        // Si no hay restricciones, aceptar
        if (pda.getRestricciones() == null || pda.getRestricciones().isEmpty()) {
            return true;
        }
        
        // Contar ocurrencias de cada símbolo
        Map<Character, Integer> conteoSimbolos = new HashMap<>();
        for (char c : cadena.toCharArray()) {
            conteoSimbolos.put(c, conteoSimbolos.getOrDefault(c, 0) + 1);
        }
        
        // Mapear símbolos a variables y obtener valores
        Map<String, Integer> valoresVariables = new HashMap<>();
        Map<Character, String> simboloAVariable = pda.getSimboloAVariable();
        
        for (Map.Entry<Character, Integer> entry : conteoSimbolos.entrySet()) {
            String variable = simboloAVariable.get(entry.getKey());
            if (variable != null) {
                valoresVariables.put(variable, entry.getValue());
            }
        }
        
        // Validar cada restricción
        for (Restriccion restriccion : pda.getRestricciones()) {
            String variable = restriccion.getVariable();
            String operador = restriccion.getOperador();
            String expresion = restriccion.getExpresion();
            
            Integer valorVariable = valoresVariables.get(variable);
            if (valorVariable == null) {
                valorVariable = 0; // Si la variable no aparece, su valor es 0
            }
            
            // Evaluar la expresión del lado derecho
            int valorEsperado = evaluarExpresion(expresion, valoresVariables);
            
            // Verificar la restricción
            boolean cumple = false;
            switch (operador) {
                case "=":
                    cumple = (valorVariable == valorEsperado);
                    break;
                case ">":
                    cumple = (valorVariable > valorEsperado);
                    break;
                case ">=":
                    cumple = (valorVariable >= valorEsperado);
                    break;
            }
            
            if (!cumple) {
                return false; // Si alguna restricción no se cumple, rechazar
            }
        }
        
        return true; // Todas las restricciones se cumplen
    }
    
    private int evaluarExpresion(String expresion, Map<String, Integer> valoresVariables) {
        expresion = expresion.trim();
        
        // Si es un número directo
        try {
            return Integer.parseInt(expresion);
        } catch (NumberFormatException e) {
            // No es un número, continuar
        }
        
        // Si es una variable sola (ej: "n")
        if (valoresVariables.containsKey(expresion)) {
            return valoresVariables.get(expresion);
        }
        
        // Si es una expresión como "2n", "n+2", "3m", etc.
        // Buscar patrones como "2n", "3m", "n+2", etc.
        expresion = expresion.replaceAll("\\s+", "");
        
        // Patrón: número seguido de variable (ej: "2n", "3m")
        if (expresion.matches("\\d+[a-z]")) {
            int coeficiente = Integer.parseInt(expresion.replaceAll("[a-z]", ""));
            String variable = expresion.replaceAll("\\d+", "");
            Integer valor = valoresVariables.get(variable);
            if (valor != null) {
                return coeficiente * valor;
            }
            return 0;
        }
        
        // Patrón: variable + número (ej: "n+2", "m+5")
        if (expresion.matches("[a-z]\\+\\d+")) {
            String[] partes = expresion.split("\\+");
            String variable = partes[0];
            int constante = Integer.parseInt(partes[1]);
            Integer valor = valoresVariables.get(variable);
            if (valor != null) {
                return valor + constante;
            }
            return constante;
        }
        
        // Patrón: variable - número (ej: "n-2")
        if (expresion.matches("[a-z]-\\d+")) {
            String[] partes = expresion.split("-");
            String variable = partes[0];
            int constante = Integer.parseInt(partes[1]);
            Integer valor = valoresVariables.get(variable);
            if (valor != null) {
                return valor - constante;
            }
            return -constante;
        }
        
        // Si no se puede evaluar, retornar 0
        return 0;
    }
}
