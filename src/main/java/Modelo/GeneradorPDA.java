package Modelo;

import java.util.*;

public class GeneradorPDA {
    private int contadorEstados = 0;

    public PDA generar(LenguajeDescriptor ld) {
        contadorEstados = 0;
        PDA pda = new PDA();

        List<Character> simbolos = ld.getSimbolos();
        List<String> variables = ld.getVariables();
        
        // Guardar restricciones y mapeo de símbolos a variables
        pda.setRestricciones(ld.getRestricciones());
        Map<Character, String> simboloAVariable = new HashMap<>();
        for (int i = 0; i < simbolos.size() && i < variables.size(); i++) {
            simboloAVariable.put(simbolos.get(i), variables.get(i));
        }
        pda.setSimboloAVariable(simboloAVariable);

        String estadoInicial = nuevoEstado();
        pda.addEstado(estadoInicial, true, false);

        String estadoActual = estadoInicial;

        for (int i = 0; i < simbolos.size(); i++) {
            char simbolo = simbolos.get(i);
            String variable = variables.get(i);
            String nombrePila = String.valueOf(simbolo).toUpperCase();

            pda.addPila(nombrePila);

            String estadoLectura = nuevoEstado();
            pda.addEstado(estadoLectura, false, false);

            if (i == 0) {
                pda.addTransicion(estadoActual, nombrePila, simbolo, "X0", estadoActual, nombrePila + "X0");
            } else {
                pda.addTransicion(estadoActual, nombrePila, simbolo, "X0", estadoActual, nombrePila + "X0");
            }

            pda.addTransicion(estadoActual, nombrePila, simbolo, nombrePila, estadoActual, nombrePila + nombrePila);

            pda.addTransicion(estadoActual, nombrePila, null, "X0", estadoLectura, "X0");
            pda.addTransicion(estadoActual, nombrePila, null, nombrePila, estadoLectura, nombrePila);

            estadoActual = estadoLectura;
        }

        String estadoVerificacion = nuevoEstado();
        pda.addEstado(estadoVerificacion, false, false);

        for (int i = simbolos.size() - 1; i >= 0; i--) {
            String nombrePila = String.valueOf(simbolos.get(i)).toUpperCase();
            pda.addTransicion(estadoActual, nombrePila, null, nombrePila, estadoVerificacion, "ε");
        }

        String estadoFinal = nuevoEstado();
        pda.addEstado(estadoFinal, false, true);

        for (String nombrePila : pda.getNombresPilas()) {
            pda.addTransicion(estadoVerificacion, nombrePila, null, "X0", estadoFinal, "X0");
        }

        return pda;
    }

    private String nuevoEstado() {
        return "q" + (contadorEstados++);
    }
}
