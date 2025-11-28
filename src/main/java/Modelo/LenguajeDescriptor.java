package Modelo;

import java.util.List;

public class LenguajeDescriptor {
    private List<Character> simbolos;
    private List<String> variables;
    private List<Restriccion> restricciones;

    public LenguajeDescriptor(List<Character> simbolos, List<String> variables, 
                              List<Restriccion> restricciones) {
        this.simbolos = simbolos;
        this.variables = variables;
        this.restricciones = restricciones;
    }

    public List<Character> getSimbolos() { return simbolos; }
    public List<String> getVariables() { return variables; }
    public List<Restriccion> getRestricciones() { return restricciones; }
}
