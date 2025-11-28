package Modelo;

import java.util.*;

public class PDA {
    private Set<String> estados = new HashSet<>();
    private String estadoInicial;
    private Set<String> estadosAceptacion = new HashSet<>();
    private Map<TransicionClave, TransicionAccion> delta = new HashMap<>();
    private List<TransicionCompleta> transicionesCompletas = new ArrayList<>();
    private List<String> nombresPilas = new ArrayList<>();
    private List<Restriccion> restricciones = new ArrayList<>();
    private Map<Character, String> simboloAVariable = new HashMap<>(); // Mapeo símbolo -> variable

    public void addEstado(String q, boolean esInicial, boolean esAceptacion) {
        estados.add(q);
        if (esInicial) estadoInicial = q;
        if (esAceptacion) estadosAceptacion.add(q);
    }

    public void addPila(String nombrePila) {
        if (!nombresPilas.contains(nombrePila)) {
            nombresPilas.add(nombrePila);
        }
    }

    public void addTransicion(String estadoOrigen, String pila, Character simbolo, String topePila,
                              String nuevoEstado, String operacionPila) {
        TransicionClave clave = new TransicionClave(pila, simbolo, topePila);
        TransicionAccion accion = new TransicionAccion(nuevoEstado, operacionPila);
        delta.put(clave, accion);
        transicionesCompletas.add(new TransicionCompleta(estadoOrigen, clave, accion));
    }

    // Método de compatibilidad hacia atrás
    public void addTransicion(String pila, Character simbolo, String topePila,
                              String nuevoEstado, String operacionPila) {
        // Si no se especifica el estado origen, intentamos inferirlo
        // Esto es para mantener compatibilidad con código existente
        addTransicion(null, pila, simbolo, topePila, nuevoEstado, operacionPila);
    }

    public void setRestricciones(List<Restriccion> restricciones) {
        this.restricciones = restricciones;
    }
    
    public void setSimboloAVariable(Map<Character, String> simboloAVariable) {
        this.simboloAVariable = simboloAVariable;
    }

    public Set<String> getEstados() { return estados; }
    public String getEstadoInicial() { return estadoInicial; }
    public Set<String> getEstadosAceptacion() { return estadosAceptacion; }
    public Map<TransicionClave, TransicionAccion> getDelta() { return delta; }
    public List<TransicionCompleta> getTransicionesCompletas() { return transicionesCompletas; }
    public List<String> getNombresPilas() { return nombresPilas; }
    public List<Restriccion> getRestricciones() { return restricciones; }
    public Map<Character, String> getSimboloAVariable() { return simboloAVariable; }
}
