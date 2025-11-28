package Modelo;

public class TransicionAccion {
    private String nuevoEstado;
    private String operacionPila;

    public TransicionAccion(String nuevoEstado, String operacionPila) {
        this.nuevoEstado = nuevoEstado;
        this.operacionPila = operacionPila;
    }

    public String getNuevoEstado() { return nuevoEstado; }
    public String getOperacionPila() { return operacionPila; }

    @Override
    public String toString() {
        return "-> " + nuevoEstado + " (" + operacionPila + ")";
    }
}
