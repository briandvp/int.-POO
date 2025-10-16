// Mascota.java
public class Mascota {
    private String nombre;
    private String especie;
    private int edad; // en años

    public Mascota(String nombre, String especie, int edad) {
        this.nombre = nombre;
        this.especie = especie;
        this.edad = Math.max(0, edad);
    }

    public void mostrarInfo() {
        System.out.printf("Mascota: %s | Especie: %s | Edad: %d años%n",
                nombre, especie, edad);
    }

    public void cumplirAnios() {
        edad++;
    }

    // Getters
    public String getNombre() { return nombre; }
    public String getEspecie() { return especie; }
    public int getEdad() { return edad; }
}
