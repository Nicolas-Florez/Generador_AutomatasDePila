package Modelo;

import java.util.*;

public class AutomataDemo {
    private String nombre;
    private List<Character> simbolos;
    private List<Restriccion> restricciones;
    private String descripcion;

    public AutomataDemo(String nombre, List<Character> simbolos, 
                       List<Restriccion> restricciones, String descripcion) {
        this.nombre = nombre;
        this.simbolos = simbolos;
        this.restricciones = restricciones;
        this.descripcion = descripcion;
    }

    public String getNombre() { return nombre; }
    public List<Character> getSimbolos() { return simbolos; }
    public List<Restriccion> getRestricciones() { return restricciones; }
    public String getDescripcion() { return descripcion; }

    public static AutomataDemo[] obtenerDemos() {
        return new AutomataDemo[]{
            new AutomataDemo(
                "Demo 1: a^n b^m donde n>0, m=2n",
                Arrays.asList('a', 'b'),
                Arrays.asList(
                    new Restriccion("n", ">", "0"),
                    new Restriccion("m", "=", "2n")
                ),
                "Lenguaje donde hay el doble de 'b' que de 'a'"
            ),
            new AutomataDemo(
                "Demo 2: a^n b^m c^p donde n>=0, m>n, p=n",
                Arrays.asList('a', 'b', 'c'),
                Arrays.asList(
                    new Restriccion("n", ">=", "0"),
                    new Restriccion("m", ">", "n"),
                    new Restriccion("p", "=", "n")
                ),
                "Lenguaje con tres símbolos y restricciones complejas"
            )
        };
    }
}
