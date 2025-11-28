package Modelo;

public class Restriccion {
    private String variable;
    private String operador;
    private String expresion;

    public Restriccion(String variable, String operador, String expresion) {
        this.variable = variable;
        this.operador = operador;
        this.expresion = expresion;
    }

    public String getVariable() { return variable; }
    public String getOperador() { return operador; }
    public String getExpresion() { return expresion; }

    @Override
    public String toString() {
        return variable + " " + operador + " " + expresion;
    }

    public static String[] getOperadoresDisponibles() {
        return new String[]{"=", ">", ">="};
    }
}
