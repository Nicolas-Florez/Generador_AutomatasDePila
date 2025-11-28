package Modelo;

public class BloquePatron {
    private char simbolo;
    private String variable;

    public BloquePatron(char simbolo, String variable) {
        this.simbolo = simbolo;
        this.variable = variable;
    }

    public char getSimbolo() { return simbolo; }
    public String getVariable() { return variable; }

    @Override
    public String toString() {
        return simbolo + "^" + variable;
    }
}
