// NaveEspacial.java
public class NaveEspacial {
    private String nombre;
    private double combustible; // unidades actuales
    private final double MAX_COMBUSTIBLE;

    public NaveEspacial(String nombre, double combustibleInicial, double maxCombustible) {
        this.nombre = nombre;
        this.MAX_COMBUSTIBLE = Math.max(1.0, maxCombustible);
        this.combustible = Math.min(Math.max(0.0, combustibleInicial), MAX_COMBUSTIBLE);
    }

    // Despegar consume 10 unidades (regla arbitraria) y requiere >=10 para despegar.
    public boolean despegar() {
        double costoDespegue = 10.0;
        if (combustible >= costoDespegue) {
            combustible -= costoDespegue;
            System.out.printf("%s ha despegado. -%.2f combustible.%n", nombre, costoDespegue);
            return true;
        } else {
            System.out.printf("No hay suficiente combustible para despegar (%s). Se requieren %.2f unidades.%n",
                    nombre, costoDespegue);
            return false;
        }
    }

    // Avanzar consume 1 unidad por cada unidad de distancia (regla simple)
    public boolean avanzar(double distancia) {
        if (distancia < 0) {
            System.out.println("Distancia inválida.");
            return false;
        }
        double combustibleNecesario = distancia; // 1:1
        if (combustible >= combustibleNecesario) {
            combustible -= combustibleNecesario;
            System.out.printf("%s avanzó %.2f unidades. -%.2f combustible.%n", nombre, distancia, combustibleNecesario);
            return true;
        } else {
            System.out.printf("No hay suficiente combustible para avanzar %.2f unidades. Combustible actual: %.2f%n",
                    distancia, combustible);
            return false;
        }
    }

    public void recargarCombustible(double cantidad) {
        if (cantidad <= 0) {
            System.out.println("Cantidad a recargar debe ser positiva.");
            return;
        }
        double nueva = combustible + cantidad;
        if (nueva > MAX_COMBUSTIBLE) {
            System.out.printf("Se recargaron %.2f unidades (llegó al máximo: %.2f).%n",
                    MAX_COMBUSTIBLE - combustible, MAX_COMBUSTIBLE);
            combustible = MAX_COMBUSTIBLE;
        } else {
            combustible = nueva;
            System.out.printf("Se recargaron %.2f unidades. Combustible actual: %.2f%n", cantidad, combustible);
        }
    }

    public void mostrarEstado() {
        System.out.printf("Nave: %s | Combustible: %.2f/%.2f%n", nombre, combustible, MAX_COMBUSTIBLE);
    }

    // Getters
    public String getNombre() { return nombre; }
    public double getCombustible() { return combustible; }
    public double getMaxCombustible() { return MAX_COMBUSTIBLE; }
}
