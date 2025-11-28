package Modelo;

import java.util.*;

public class ConfiguracionPDA {
    private String estado;
    private String entradaRestante;
    private Map<String, Deque<String>> pilas;

    public ConfiguracionPDA(String estado, String entradaRestante, Map<String, Deque<String>> pilas) {
        this.estado = estado;
        this.entradaRestante = entradaRestante;
        this.pilas = new HashMap<>();
        for (Map.Entry<String, Deque<String>> entry : pilas.entrySet()) {
            this.pilas.put(entry.getKey(), new ArrayDeque<>(entry.getValue()));
        }
    }

    public String getEstado() { return estado; }
    public String getEntradaRestante() { return entradaRestante; }
    public Map<String, Deque<String>> getPilas() { return pilas; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("(").append(estado).append(", \"").append(entradaRestante).append("\", Pilas: {");
        for (Map.Entry<String, Deque<String>> entry : pilas.entrySet()) {
            sb.append(entry.getKey()).append("=").append(entry.getValue()).append(" ");
        }
        sb.append("})");
        return sb.toString();
    }
}

