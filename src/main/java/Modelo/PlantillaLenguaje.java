package Modelo;

public class PlantillaLenguaje {
    private String nombre;
    private String descripcion;
    private BloqueConfig[] bloques;
    private RestriccionConfig[] restricciones;

    public PlantillaLenguaje(String nombre, String descripcion, 
                            BloqueConfig[] bloques, RestriccionConfig[] restricciones) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.bloques = bloques;
        this.restricciones = restricciones;
    }

    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }
    public BloqueConfig[] getBloques() { return bloques; }
    public RestriccionConfig[] getRestricciones() { return restricciones; }

    public static class BloqueConfig {
        public String simbolo;
        public String variable;

        public BloqueConfig(String simbolo, String variable) {
            this.simbolo = simbolo;
            this.variable = variable;
        }
    }

    public static class RestriccionConfig {
        public String variable;
        public String tipo;
        public String expresion;

        public RestriccionConfig(String variable, String tipo, String expresion) {
            this.variable = variable;
            this.tipo = tipo;
            this.expresion = expresion;
        }
    }

    public static PlantillaLenguaje[] obtenerPlantillas() {
        return new PlantillaLenguaje[]{
            new PlantillaLenguaje(
                "L1: 0^n 1^n (Paréntesis Balanceados)",
                "Lenguaje clásico: igual cantidad de 0s y 1s",
                new BloqueConfig[]{
                    new BloqueConfig("0", "n"),
                    new BloqueConfig("1", "n")
                },
                new RestriccionConfig[]{
                    new RestriccionConfig("n", "> (mayor que)", "0")
                }
            ),
            new PlantillaLenguaje(
                "L2: 0^n 1^m donde m > n",
                "Más 1s que 0s",
                new BloqueConfig[]{
                    new BloqueConfig("0", "n"),
                    new BloqueConfig("1", "m")
                },
                new RestriccionConfig[]{
                    new RestriccionConfig("n", "> (mayor que)", "0"),
                    new RestriccionConfig("m", "> (mayor que)", "n")
                }
            ),
            new PlantillaLenguaje(
                "L3: 0^n 1^2n (El doble de 1s)",
                "Cantidad de 1s es el doble de 0s",
                new BloqueConfig[]{
                    new BloqueConfig("0", "n"),
                    new BloqueConfig("1", "m")
                },
                new RestriccionConfig[]{
                    new RestriccionConfig("n", "> (mayor que)", "0"),
                    new RestriccionConfig("m", "= (igual a)", "2n")
                }
            ),
            new PlantillaLenguaje(
                "L4: a^n b^n c^n (Tres bloques iguales)",
                "Igual cantidad de a, b y c",
                new BloqueConfig[]{
                    new BloqueConfig("a", "n"),
                    new BloqueConfig("b", "n"),
                    new BloqueConfig("c", "n")
                },
                new RestriccionConfig[]{
                    new RestriccionConfig("n", "> (mayor que)", "0")
                }
            ),
            new PlantillaLenguaje(
                "L5: 1^n 2^m donde n es par",
                "n debe ser par (0, 2, 4, 6...)",
                new BloqueConfig[]{
                    new BloqueConfig("1", "n"),
                    new BloqueConfig("2", "m")
                },
                new RestriccionConfig[]{
                    new RestriccionConfig("n", "par", ""),
                    new RestriccionConfig("m", "> (mayor que)", "0")
                }
            )
        };
    }
}
