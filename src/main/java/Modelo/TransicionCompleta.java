package Modelo;

public class TransicionCompleta {
    private String estadoOrigen;
    private TransicionClave clave;
    private TransicionAccion accion;

    public TransicionCompleta(String estadoOrigen, TransicionClave clave, TransicionAccion accion) {
        this.estadoOrigen = estadoOrigen;
        this.clave = clave;
        this.accion = accion;
    }

    public String getEstadoOrigen() { return estadoOrigen; }
    public TransicionClave getClave() { return clave; }
    public TransicionAccion getAccion() { return accion; }
    public String getEstadoDestino() { return accion.getNuevoEstado(); }
}

