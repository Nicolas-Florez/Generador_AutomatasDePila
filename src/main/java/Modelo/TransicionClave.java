package Modelo;

import java.util.Objects;

public class TransicionClave {
    private String pila;
    private Character simboloEntrada;
    private String topePila;

    public TransicionClave(String pila, Character simboloEntrada, String topePila) {
        this.pila = pila;
        this.simboloEntrada = simboloEntrada;
        this.topePila = topePila;
    }

    public String getPila() { return pila; }
    public Character getSimboloEntrada() { return simboloEntrada; }
    public String getTopePila() { return topePila; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof TransicionClave)) return false;
        TransicionClave that = (TransicionClave) o;
        return Objects.equals(pila, that.pila) &&
               Objects.equals(simboloEntrada, that.simboloEntrada) &&
               Objects.equals(topePila, that.topePila);
    }

    @Override
    public int hashCode() {
        return Objects.hash(pila, simboloEntrada, topePila);
    }

    @Override
    public String toString() {
        String entrada = simboloEntrada == null ? "ε" : String.valueOf(simboloEntrada);
        return pila + "," + entrada + "," + topePila;
    }
}
